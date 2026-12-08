package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Long idVehicule, int jours, VehiculeOffre offre);
    Vehicule desaffecterAgence(Long id);
    Vehicule affecterAgence(Long id,Long agenceId);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> findVehiculesByTarifMin(BigDecimal tarif);
    Vehicule findByImmatriculation(String immatriculation);
    List<Vehicule> findVehiculesByAgenceEffectif(Integer effectif);
    List<String> findAllMarques();
    List<Vehicule> findVehiculesAboveAverageTarif();
    Vehicule addDefaultVehicule();
}
