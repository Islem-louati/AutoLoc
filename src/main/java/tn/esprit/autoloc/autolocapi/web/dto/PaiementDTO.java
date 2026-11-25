package tn.esprit.autoloc.autolocapi.web.dto;


import lombok.Data;
import tn.esprit.autoloc.autolocapi.domain.ModePaiement;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PaiementDTO {
    private Long idPaiement;
    private BigDecimal montant;
    private LocalDate datePaiement;
    private ModePaiement modePaiement;
    private Long idContrat; // Optionnel pour la consultation
}
