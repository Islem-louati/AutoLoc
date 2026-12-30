package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.calcul.ITarificationStrategy;
import tn.esprit.autoloc.autolocapi.calcul.LongueDureeStrategy;
import tn.esprit.autoloc.autolocapi.calcul.StandardStrategy;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.calcul.WeekendStrategy;
import tn.esprit.autoloc.autolocapi.domain.*;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;
import tn.esprit.autoloc.autolocapi.service.VehiculeServiceImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock private IVehiculeRepository repository;
    @Mock private IAgenceRepository agenceRepository;
    @Mock private IEquipementRepository equipementRepository;
    private VehiculeServiceImpl service;

    @BeforeEach
    void setUp() {
        List<ITarificationStrategy> strategies = List.of(
                new StandardStrategy(),
                new WeekendStrategy(),
                new LongueDureeStrategy()
        );
        service = new VehiculeServiceImpl(repository, strategies, agenceRepository, equipementRepository);
    }

    private Vehicule vehicule(double tarif) {
        Vehicule v = new Vehicule();
        v.setIdVehicule(1L);
        v.setImmatriculation("123TUN1");
        v.setMarque("Renault");
        v.setModele("Clio");
        v.setCategorie(CategorieVehicule.CITADINE);
        v.setStatut(StatutVehicule.DISPONIBLE);
        v.setTarifJournalier(BigDecimal.valueOf(tarif));
        return v;
    }

    // ===== create / findById =====

    @Test
    void createRefuseDonneesInvalides() {
        Vehicule v = vehicule(60);
        v.setMarque("");
        assertThrows(IllegalArgumentException.class, () -> service.create(v));
    }

    @Test
    void findByIdIntrouvable() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.findById(9L));
    }

    // ===== calculTarif (Strategy) =====

    @Test
    void calculTarif_standard() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(100)));
        assertEquals(500.0, service.calculTarif(1L, 5, VehiculeOffre.STANDARD));
    }

    @Test
    void calculTarif_weekend() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(100)));
        assertEquals(400.0, service.calculTarif(1L, 5, VehiculeOffre.WEEKEND));
    }

    @Test
    void calculTarif_longueDuree_sansRemise5() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(100)));
        assertEquals(750.0, service.calculTarif(1L, 10, VehiculeOffre.LONGUE_DUREE));
    }

    @Test
    void calculTarif_longueDuree_avecRemise5() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(500)));
        assertEquals(3562.5, service.calculTarif(1L, 10, VehiculeOffre.LONGUE_DUREE), 0.01);
    }

    @Test
    void calculTarif_offreInconnue_throws() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(100)));
        assertThrows(IllegalArgumentException.class,
                () -> service.calculTarif(1L, 5, null));
    }

    // ===== affecter / désaffecter agence =====

    @Test
    void affecterAgence_ok() {
        Vehicule v = vehicule(100);
        Agence a = new Agence(); a.setIdAgence(2L); a.setNom("Agence Test");
        when(repository.findById(1L)).thenReturn(Optional.of(v));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(a));
        when(repository.save(v)).thenReturn(v);
        service.affecterAgence(1L, 2L);
        assertSame(a, v.getAgence());
    }

    @Test
    void affecterAgence_notFound_throws() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(100)));
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.affecterAgence(1L, 99L));
    }

    @Test
    void desaffecterAgence_ok() {
        Vehicule v = vehicule(100);
        v.setAgence(new Agence());
        when(repository.findById(1L)).thenReturn(Optional.of(v));
        when(repository.save(v)).thenReturn(v);
        service.desaffecterAgence(1L);
        assertNull(v.getAgence());
    }

    // ===== affecter équipement =====

    @Test
    void affecterEquipement_ok() {
        Vehicule v = vehicule(100);
        Equipement e = new Equipement(); e.setIdEquipement(5L); e.setLibelle("GPS");
        when(repository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(5L)).thenReturn(Optional.of(e));
        when(repository.save(v)).thenReturn(v);
        service.affecterEquipement(1L, 5L);
        assertTrue(v.getEquipements().contains(e));
        assertTrue(e.getVehicules().contains(v));
    }

    @Test
    void affecterEquipement_notFound_throws() {
        when(repository.findById(1L)).thenReturn(Optional.of(vehicule(100)));
        when(equipementRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.affecterEquipement(1L, 99L));
    }

    // ===== check =====

    @Test
    void check_null_returnsFalse() {
        assertFalse(service.check(null, true));
    }

    @Test
    void check_valid_returnsTrue() {
        assertTrue(service.check(vehicule(100), true));
    }

    // ===== addDefaultVehicule =====

    @Test
    void addDefaultVehicule_ok() {
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));
        Vehicule v = service.addDefaultVehicule();
        assertNotNull(v.getImmatriculation());
        assertTrue(v.getImmatriculation().startsWith("TUN-"));
        assertEquals("Par défaut", v.getMarque());
    }

    // ===== recherches JPQL =====

    @Test
    void findVehiculesByTarifMin_ok() {
        when(repository.findByTarifJournalierGreaterThanEqual(any(), any())).thenReturn(List.of(vehicule(100)));
        assertEquals(1, service.findVehiculesByTarifMin(BigDecimal.TEN).size());
    }

    @Test
    void findByImmatriculation_ok() {
        Vehicule v = vehicule(100);
        when(repository.findByImmatriculationJPQL("123TUN1")).thenReturn(Optional.of(v));
        assertSame(v, service.findByImmatriculation("123TUN1"));
    }

    @Test
    void findByImmatriculation_notFound_throws() {
        when(repository.findByImmatriculationJPQL("XX")).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.findByImmatriculation("XX"));
    }

    @Test
    void findVehiculesByAgenceEffectif_ok() {
        when(repository.findByAgenceEffectifGreaterThanEqualJPQL(5)).thenReturn(List.of(vehicule(100)));
        assertEquals(1, service.findVehiculesByAgenceEffectif(5).size());
    }

    @Test
    void findAllMarques_ok() {
        when(repository.findAllMarquesJPQL()).thenReturn(List.of("Renault", "Peugeot"));
        assertEquals(2, service.findAllMarques().size());
    }

    @Test
    void findVehiculesAboveAverageTarif_ok() {
        when(repository.findVehiculesAboveAverageTarifJPQL()).thenReturn(List.of(vehicule(100)));
        assertEquals(1, service.findVehiculesAboveAverageTarif().size());
    }
}