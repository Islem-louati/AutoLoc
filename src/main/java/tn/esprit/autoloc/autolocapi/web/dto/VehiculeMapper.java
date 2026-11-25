package tn.esprit.autoloc.autolocapi.web.dto;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
    VehiculeDTO toDto(Vehicule vehicule);
    Vehicule fromDto(VehiculeDTO dto);
    List<VehiculeDTO> toDtoList(List<Vehicule> vehicules);
    List<Vehicule> fromDtoList(List<VehiculeDTO> dtos);
}
