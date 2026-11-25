package tn.esprit.autoloc.autolocapi.web.dto;


import lombok.Data;
import java.time.LocalDate;

@Data
public class MaintenanceDTO {
    private Long idMaintenance;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String description;
    private Long idVehicule;
}