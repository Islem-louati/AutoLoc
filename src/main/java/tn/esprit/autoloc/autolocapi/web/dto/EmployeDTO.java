package tn.esprit.autoloc.autolocapi.web.dto;


import lombok.Data;
import tn.esprit.autoloc.autolocapi.domain.RoleEmploye;

@Data
public class EmployeDTO {
    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
    private Long idAgence; // On utilise l'ID au lieu de l'entité pour éviter les boucles
}