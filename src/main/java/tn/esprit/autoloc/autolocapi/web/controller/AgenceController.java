package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.repository.AgenceVehiculeCountDTO;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDTO;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceMapper;

import java.util.List;

@RestController
@RequestMapping("agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences de location")
public class AgenceController {

    private final IAgenceService agenceService;
    private final AgenceMapper mapper;

    @Operation(summary = "Lister les agences", description = "Retourne la liste complète des agences")
    @GetMapping
    public List<AgenceDTO> findAll() {
        // Utilisation de toDtoList
        return mapper.toDtoList(agenceService.findAll());
    }

    @Operation(summary = "Consulter une agence")
    @GetMapping("{id}")
    public AgenceDTO findById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return mapper.toDto(agenceService.findById(id));
    }

    @Operation(summary = "Ajouter une agence")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceDTO dto) {
        // Utilisation de fromDto
        Agence entity = mapper.fromDto(dto);
        Agence saved = agenceService.create(entity);
        return mapper.toDto(saved);
    }

    @Operation(summary = "Modifier une agence")
    @PutMapping("{id}")
    public AgenceDTO update( @Valid @PathVariable Long id, @RequestBody AgenceDTO dto) {
        // Utilisation de fromDto
        Agence entity = mapper.fromDto(dto);
        Agence updated = agenceService.update(id, entity);
        return mapper.toDto(updated);
    }

    @Operation(summary = "Supprimer une agence")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @GetMapping("{id}/simulation")
    public String simuler(@PathVariable Long id,
                          @RequestParam int jours,
                          @RequestParam tn.esprit.autoloc.autolocapi.calcul.VehiculeOffre offre) {
        return agenceService.simuler(id, jours, offre);
    }

    @PutMapping("{id}/employes")
    public AgenceDTO addEmployes(@PathVariable Long id, @RequestBody List<Employe> employes) {
        Agence agence = agenceService.addEmployesToAgence(id, employes);
        return mapper.toDto(agence);
    }
    @GetMapping("search/by-nom")
    public AgenceDTO findByNom(@RequestParam String nom) {
        return mapper.toDto(agenceService.findByNomExact(nom));
    }
    @GetMapping("search/by-adresse")
    public List<AgenceDTO> findByAdresse(@RequestParam String adresse) {
        return mapper.toDtoList(agenceService.findByAdressePartielle(adresse));
    }
    @GetMapping("stats/vehicules")
    public List<AgenceVehiculeCountDTO> getStats() {
        return agenceService.getAgencesWithVehiculeCount();
    }
}