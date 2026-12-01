package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import java.time.LocalDate;

@Data
public class ReservationDTO {
    private Long idReservation;

    @NotNull(message = "La date de début est obligatoire")
    @FutureOrPresent(message = "La date de début doit être dans le présent ou le futur")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "Le statut est obligatoire")
    private StatutReservation statut;

    @NotNull(message = "L'ID du véhicule est obligatoire")
    private Long idVehicule;

    @NotNull(message = "L'ID du client est obligatoire")
    private Long idClient;
}