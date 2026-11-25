package tn.esprit.autoloc.autolocapi;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

@Disabled("Tests des anciens ateliers")
@SpringBootTest
public class AgenceTests {

    @Autowired
    private AgenceRepositoryMock basicAgenceRepository;

    @Autowired
    private IAgenceRepository fullAgenceRepository;

    @Autowired
    private IAgenceService agenceService;

    private void addAgence(CrudRepository<Agence, Long> repository) {
        int ms = (int) System.currentTimeMillis();

        Agence agence = new Agence();
        agence.setNom("Agence Ariana");
        agence.setVille("Tunis");
        agence.setAdresse("1 Rue Hedi");
        agence.setTelephone("71585874");

        Vehicule v1 = new Vehicule();
        v1.setImmatriculation("78414TUN96" + ms);
        v1.setMarque("Isuzu");
        v1.setModele("DMax");
        v1.setCategorie(CategorieVehicule.CITADINE);
        v1.setTarifJournalier(new BigDecimal("100"));
        v1.setStatut(StatutVehicule.MAINTENANCE);
        v1.setAgence(agence);

        Vehicule v2 = new Vehicule();
        v2.setImmatriculation("785414TUN95" + ms);
        v2.setMarque("Toyata");
        v2.setModele("Yaris");
        v2.setCategorie(CategorieVehicule.BERLINE);
        v2.setTarifJournalier(new BigDecimal("80"));
        v2.setStatut(StatutVehicule.DISPONIBLE);
        v2.setAgence(agence);

        Set<Vehicule> vehicules = new HashSet<>();
        vehicules.add(v1);
        vehicules.add(v2);
        agence.setVehicules(vehicules);

        repository.save(agence); // Utilisation du paramètre (plus d'erreur)
    }

    @Test
    void basicAddAgence() {
        addAgence(basicAgenceRepository);
    }

    @Test
    void fullAddAgence() {
        addAgence(fullAgenceRepository);
    }

    private void loadAgence(CrudRepository<Agence, Long> repository, String typeDepot) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Chargement via ").append(typeDepot).append(" ===\n");

        for (Agence agence : repository.findAll()) {
            sb.append("Agence id=").append(agence.getIdAgence())
                    .append(", nom=").append(agence.getNom())
                    .append(", nb vehicules=").append(agence.getVehicules().size())
                    .append("\n");

            for (Vehicule v : agence.getVehicules()) {
                sb.append("vehicule id=").append(v.getIdVehicule())
                        .append(", immatriculation=").append(v.getImmatriculation())
                        .append("\n");
            }
        }
        fail(sb.toString());
    }

    @Test
    void basicLoadAgence() {
        loadAgence(basicAgenceRepository, "CrudRepository (basic)");
    }

    @Test
    void fullLoadAgence() {
        loadAgence(fullAgenceRepository, "JpaRepository (full)");
    }

    @Test
    void loadSortedAgences() {
        StringBuilder sb = new StringBuilder();
        Sort sort = Sort.by(Sort.Direction.DESC, "idAgence");

        for (Agence agence : fullAgenceRepository.findAll(sort)) {
            sb.append("Agence id=").append(agence.getIdAgence())
                    .append(", nom=").append(agence.getNom())
                    .append(", ville=").append(agence.getVille())
                    .append("\n");
        }
        fail(sb.toString());
    }

    @Test
    void loadPagedAgences() {
        StringBuilder sb = new StringBuilder();
        Sort sort = Sort.by(Sort.Direction.DESC, "idAgence");
        Pageable pageable = PageRequest.of(0, 2, sort);
        Page<Agence> page = fullAgenceRepository.findAll(pageable);

        sb.append("Nombre total de pages=").append(page.getTotalPages())
                .append(", page en cours=").append(page.getNumber())
                .append("\n");

        for (Agence agence : page.getContent()) {
            sb.append("Agence id=").append(agence.getIdAgence())
                    .append(", nom=").append(agence.getNom())
                    .append(", ville=").append(agence.getVille())
                    .append("\n");
        }
        fail(sb.toString());
    }

    @Test
    void createAgence() {
        Agence agence = new Agence();
        agence.setNom("Agence Sfax");
        agence.setVille("Sfax");
        agence.setAdresse("5 Rue de la Republique");
        agence.setTelephone("74123456");

        Agence creee = agenceService.create(agence);
        assertNotNull(creee.getIdAgence());
    }
}

@Repository
interface AgenceRepositoryMock extends CrudRepository<Agence, Long> {
}