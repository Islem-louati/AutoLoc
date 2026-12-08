package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.Utils;
import tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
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
}