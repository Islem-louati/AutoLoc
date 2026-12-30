package tn.esprit.autoloc.autolocapi;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.NonUniqueResultException;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.AgenceVehiculeCountDTO;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.service.AgenceServiceImpl;
import tn.esprit.autoloc.autolocapi.service.IEmployeService;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    IAgenceRepository repository;

    @Mock
    IEmployeService employeService;

    @InjectMocks
    AgenceServiceImpl service;

    private Agence agenceValide() {
        Agence a = new Agence();
        a.setNom("Agence Test");
        a.setVille("Tunis");
        a.setAdresse("1 Rue Test");
        a.setTelephone("71000000");
        return a;
    }

    @Test
    void createRefuseIdRenseigne() {
        Agence a = agenceValide();
        a.setIdAgence(12L);
        assertThrows(IllegalArgumentException.class, () -> service.create(a));
        verify(repository, never()).save(any());
    }

    @Test
    void createRefuseDonneesInvalides() {
        Agence a = agenceValide();
        a.setNom(" ");
        assertThrows(IllegalArgumentException.class, () -> service.create(a));
    }

    @Test
    void createEnregistreAgenceValide() {
        Agence a = agenceValide();
        when(repository.save(a)).thenReturn(a);
        assertSame(a, service.create(a));
    }

    @Test
    void findByIdIntrouvable() {
        when(repository.findById(42L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.findById(42L));
    }

    @Test
    void deleteByIdIntrouvable() {
        when(repository.existsById(42L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(42L));
        verify(repository, never()).deleteById(any());
    }

    @Test
    void updateCopieLesChamps() {
        Agence existante = agenceValide();
        existante.setIdAgence(1L);
        Agence nouvelle = agenceValide();
        nouvelle.setNom("Nouveau nom");
        when(repository.findById(1L)).thenReturn(Optional.of(existante));
        when(repository.save(existante)).thenReturn(existante);

        assertEquals("Nouveau nom", service.update(1L, nouvelle).getNom());
    }

    @Test
    void hasVehiculesVraiSiListeNonVide() {
        Agence a = agenceValide();
        a.getVehicules().add(new Vehicule());
        when(repository.findById(1L)).thenReturn(Optional.of(a));
        assertTrue(service.hasVehicules(1L));
    }
    @Test
    void hasVehicules_true() {
        Agence a = new Agence();
        a.setIdAgence(1L);
        a.setVehicules(Set.of(new Vehicule()));
        when(repository.findById(1L)).thenReturn(Optional.of(a));
        assertTrue(service.hasVehicules(1L));
    }

    @Test
    void hasVehicules_false() {
        Agence a = new Agence();
        a.setIdAgence(1L);
        a.setVehicules(Set.of());
        when(repository.findById(1L)).thenReturn(Optional.of(a));
        assertFalse(service.hasVehicules(1L));
    }

    @Test
    void findByNomExact_ok() {
        Agence a = new Agence();
        a.setNom("Ariana");
        when(repository.findByNom("Ariana")).thenReturn(List.of(a));
        assertSame(a, service.findByNomExact("Ariana"));
    }

    @Test
    void findByNomExact_notFound_throws() {
        when(repository.findByNom("X")).thenReturn(List.of());
        assertThrows(ResourceNotFoundException.class, () -> service.findByNomExact("X"));
    }

    @Test
    void findByNomExact_multiple_throws() {
        when(repository.findByNom("X")).thenReturn(List.of(new Agence(), new Agence()));
        assertThrows(NonUniqueResultException.class, () -> service.findByNomExact("X"));
    }

    @Test
    void findByAdressePartielle_ok() {
        when(repository.findByAdresseContaining("Tunis")).thenReturn(List.of(new Agence()));
        assertEquals(1, service.findByAdressePartielle("Tunis").size());
    }

    @Test
    void getAgencesWithVehiculeCount_ok() {
        when(repository.findAgencesWithVehiculeCount()).thenReturn(List.of());
        assertTrue(service.getAgencesWithVehiculeCount().isEmpty());
    }

    @Test
    void simuler_basique_throws() {
        assertThrows(UnsupportedOperationException.class,
                () -> service.simuler(1L, 1, VehiculeOffre.STANDARD));
    }

    @Test
    void addEmployesToAgence_basique_throws() {
        assertThrows(UnsupportedOperationException.class,
                () -> service.addEmployesToAgence(1L, List.of()));
    }

    @Test
    void getAgencesWithEmployesCount_basique_throws() {
        assertThrows(UnsupportedOperationException.class,
                () -> service.getAgencesWithEmployesCount());
    }

    @Test
    void checkEffectif_sansIncoherence() {
        AgenceVehiculeCountDTO dto = mock(AgenceVehiculeCountDTO.class);
        when(dto.getEffectif()).thenReturn(2);
        when(dto.getNbEmployes()).thenReturn(2L);
        // PAS de when(dto.getNom()) ici : le code ne l'appelle que s'il y a incohérence
        when(repository.findAgencesWithEmployesCount()).thenReturn(List.of(dto));
        assertDoesNotThrow(() -> service.checkEffectif());
    }

    @Test
    void checkEffectif_avecIncoherence() {
        AgenceVehiculeCountDTO dto = mock(AgenceVehiculeCountDTO.class);
        when(dto.getEffectif()).thenReturn(2);
        when(dto.getNbEmployes()).thenReturn(5L);
        when(dto.getNom()).thenReturn("Ariana"); // ICI getNom() est bien appelé (car incohérence)
        when(repository.findAgencesWithEmployesCount()).thenReturn(List.of(dto));
        assertDoesNotThrow(() -> service.checkEffectif());
    }

    @Test
    void checkEffectif_nullValues() {
        AgenceVehiculeCountDTO dto = mock(AgenceVehiculeCountDTO.class);
        when(dto.getEffectif()).thenReturn(null);
        when(dto.getNbEmployes()).thenReturn(null);
        // PAS de when(dto.getNom()) ici : null == 0 → pas d'incohérence → getNom() jamais appelé
        when(repository.findAgencesWithEmployesCount()).thenReturn(List.of(dto));
        assertDoesNotThrow(() -> service.checkEffectif());
    }
}