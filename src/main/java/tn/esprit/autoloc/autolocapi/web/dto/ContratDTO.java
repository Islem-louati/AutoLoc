package tn.esprit.autoloc.autolocapi.web.dto;


import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ContratDTO {
    private Long idContrat;
    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private boolean valide;
    private Long idReservation; // Pour faire le lien sans exposer l'entité
}