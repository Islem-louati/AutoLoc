package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.domain.RoleEmploye;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.AgenceVehiculeCountDTO;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.service.AgenceServiceDecorator;
import tn.esprit.autoloc.autolocapi.service.IEmployeService;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceServiceDecoratorTest {

    @Mock private IAgenceRepository repository;
    @Mock private IVehiculeService vehiculeService;
    @Mock private IEmployeService employeService;
    private AgenceServiceDecorator decorator;

    @BeforeEach
    void setUp() {
        decorator = new AgenceServiceDecorator(repository, vehiculeService, employeService);
    }

    private Agence agenceAvecVehicules() {
        Agence a = new Agence();
        a.setIdAgence(1L);
        a.setNom("Ariana");
        a.setTelephone("71000000");
        Vehicule v1 = new Vehicule();
        v1.setIdVehicule(10L);
        v1.setImmatriculation("TUN-1");
        Vehicule v2 = new Vehicule();
        v2.setIdVehicule(11L);
        v2.setImmatriculation("TUN-2");
        a.setVehicules(Set.of(v1, v2));
        return a;
    }

    @Test
    void simuler_avecVehicules() {
        Agence a = agenceAvecVehicules();
        when(repository.findById(1L)).thenReturn(Optional.of(a));
        when(vehiculeService.calculTarif(10L, 5, VehiculeOffre.STANDARD)).thenReturn(500.0);
        when(vehiculeService.calculTarif(11L, 5, VehiculeOffre.STANDARD)).thenReturn(400.0);

        String result = decorator.simuler(1L, 5, VehiculeOffre.STANDARD);
        assertTrue(result.contains("900.0"));
    }

    @Test
    void simuler_sansVehicules() {
        Agence a = new Agence();
        a.setIdAgence(2L);
        a.setNom("Sousse");
        a.setTelephone("73000000");
        when(repository.findById(2L)).thenReturn(Optional.of(a));

        String result = decorator.simuler(2L, 3, VehiculeOffre.WEEKEND);
        assertTrue(result.contains("0.0"));
    }

    @Test
    void addEmployesToAgence_ok() {
        Agence a = new Agence();
        a.setIdAgence(1L);
        Employe e1 = new Employe();
        e1.setNom("A");
        e1.setRole(RoleEmploye.AGENT);
        Employe e2 = new Employe();
        e2.setNom("B");
        e2.setRole(RoleEmploye.MANAGER);

        when(repository.findById(1L)).thenReturn(Optional.of(a));
        when(employeService.create(any())).thenAnswer(i -> i.getArgument(0));
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        Agence result = decorator.addEmployesToAgence(1L, List.of(e1, e2));
        assertEquals(2, result.getEffectif());
    }

    @Test
    void getAgencesWithEmployesCount_ok() {
        when(repository.findAgencesWithEmployesCount()).thenReturn(List.of());
        List<AgenceVehiculeCountDTO> result = decorator.getAgencesWithEmployesCount();
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}