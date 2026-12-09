package tn.esprit.autoloc.autolocapi.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.io.AgenceReporterFactory;
import tn.esprit.autoloc.autolocapi.io.IAgenceReporter;
import tn.esprit.autoloc.autolocapi.io.ReportBehavior;
import tn.esprit.autoloc.autolocapi.io.ReportType;
import tn.esprit.autoloc.autolocapi.repository.AgenceVehiculeCountDTO;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;

import java.util.List;

@Service
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long> implements IAgenceService {

    public AgenceServiceImpl(IAgenceRepository repository) {
        super(repository);
    }

    @Override
    protected String getEntityName() {
        return "Agence";
    }

    @Override
    protected Long getId(Agence agence) {
        return agence.getIdAgence();
    }

    @Override
    protected void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setVille(source.getVille());
        target.setAdresse(source.getAdresse());
        target.setTelephone(source.getTelephone());
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        if (agence == null) {
            return false;
        }
        return Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getVille())
                && Utils.isNotEmpty(agence.getAdresse())
                && Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    public boolean hasVehicules(Long id) {
        return !findById(id).getVehicules().isEmpty();
    }

    @Override
    public String simuler(Long idAgence, int jours, VehiculeOffre offre) {
        throw new UnsupportedOperationException("La simulation n'est pas encore implémentée dans l'implémentation basique.");
    }

    // AJOUT : Implémentation abstraite pour satisfaire l'interface

    @Override
    public Agence addEmployesToAgence(Long idAgence, List<Employe> employes) {
        throw new UnsupportedOperationException("L'ajout d'employés n'est pas implémenté dans l'implémentation basique.");
    }
    @Override
    public Agence findByNomExact(String nom) {
        IAgenceRepository agenceRepo = (IAgenceRepository) repository;
        List<Agence> agences = agenceRepo.findByNom(nom);

        // Cas 1 : Aucun résultat -> ResourceNotFoundException (404)
        if (agences.isEmpty()) {
            throw new tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException("Agence", nom);
        }

        // Cas 2 : Plusieurs résultats -> NonUniqueResultException (409)
        if (agences.size() > 1) {
            throw new tn.esprit.autoloc.autolocapi.exception.NonUniqueResultException(
                    "Plusieurs agences trouvées avec le nom : " + nom
            );
        }

        // Cas 3 : Un seul résultat -> On le retourne
        return agences.get(0);
    }
    @Override
    public List<Agence> findByAdressePartielle(String adresse) {
        return ((IAgenceRepository) repository).findByAdresseContaining(adresse);
    }
    @Override
    public List<AgenceVehiculeCountDTO> getAgencesWithVehiculeCount() {
        return ((IAgenceRepository) repository).findAgencesWithVehiculeCount();
    }
    @Override
    @Scheduled(fixedRate = 15000)
    @ReportBehavior(type = ReportType.LOGGER)
    public void checkEffectif() {
        // 1. Créer le reporter (comme avant)
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);

        // 2. En-tête
        reporter.putHeader("vérification de l'effectif en cours...");

        // 3. Récupérer les statistiques
        List<AgenceVehiculeCountDTO> stats = ((IAgenceRepository) repository).findAgencesWithEmployesCount();

        boolean incoherenceTrouvee = false;

        // 4. Parcourir et comparer
        for (AgenceVehiculeCountDTO stat : stats) {
            int effectifEnregistre = stat.getEffectif() != null ? stat.getEffectif() : 0;
            long nbEmployesReel = stat.getNbEmployes() != null ? stat.getNbEmployes() : 0;

            if (effectifEnregistre != nbEmployesReel) {
                reporter.putEffectif("INCOHÉRENCE : Agence '" + stat.getNom() + "' - Effectif enregistré : "
                        + effectifEnregistre + ", Nombre réel : " + nbEmployesReel);
                incoherenceTrouvee = true;
            }
        }

        if (!incoherenceTrouvee) {
            reporter.putEffectif("Aucune incohérence détectée. Tous les effectifs sont conformes.");
        }

        reporter.putHeader("=== Fin du contrôle des effectifs ===");
    }
    @Override
    public List<AgenceVehiculeCountDTO> getAgencesWithEmployesCount() {
        throw new UnsupportedOperationException("Non implémenté dans l'implémentation basique");
    }
}