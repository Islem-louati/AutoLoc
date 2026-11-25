package tn.esprit.autoloc.autolocapi.web.dto;


import lombok.Data;
import java.time.LocalDate;

@Data
public class ClientDTO {
    private Long idClient;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String numPermis;
    private LocalDate dateInscription;
}
