package tn.esprit.autoloc.autolocapi.web.dto;


import lombok.Data;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import java.time.LocalDate;

@Data
public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private Long idVehicule;
    private Long idClient;
}
