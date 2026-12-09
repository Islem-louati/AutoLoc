package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findByNom(String nom);
    List<Agence> findByAdresseContaining(String adresse);

    @Query("SELECT a.nom as nom, COUNT(v) as nombreVehicules " +
            "FROM Agence a LEFT JOIN a.vehicules v " +
            "GROUP BY a.idAgence, a.nom")
    List<AgenceVehiculeCountDTO> findAgencesWithVehiculeCount();
    @Query("SELECT a.nom as nom, a.effectif as effectif, COUNT(e) as nbEmployes " +
            "FROM Agence a LEFT JOIN a.employes e " +
            "GROUP BY a.idAgence, a.nom, a.effectif")
    List<AgenceVehiculeCountDTO> findAgencesWithEmployesCount();
}
