package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif, Sort sort);
    @Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immat")
    Optional<Vehicule> findByImmatriculationJPQL(@Param("immat") String immatriculation);
    @Query("SELECT v FROM Vehicule v WHERE v.agence.effectif >= :effectif")
    List<Vehicule> findByAgenceEffectifGreaterThanEqualJPQL(@Param("effectif") Integer effectif);
    @Query("SELECT DISTINCT v.marque FROM Vehicule v")
    List<String> findAllMarquesJPQL();
    @Query("SELECT v FROM Vehicule v WHERE v.tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicule v2) ORDER BY v.tarifJournalier DESC")
    List<Vehicule> findVehiculesAboveAverageTarifJPQL();
}