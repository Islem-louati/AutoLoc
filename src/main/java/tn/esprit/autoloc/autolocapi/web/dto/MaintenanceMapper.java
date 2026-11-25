package tn.esprit.autoloc.autolocapi.web.dto;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import java.util.List;

@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    MaintenanceDTO toDto(Maintenance maintenance);

    @Mapping(target = "vehicule", ignore = true)
    Maintenance fromDto(MaintenanceDTO dto);

    List<MaintenanceDTO> toDtoList(List<Maintenance> maintenances);
    List<Maintenance> fromDtoList(List<MaintenanceDTO> dtos);
}
