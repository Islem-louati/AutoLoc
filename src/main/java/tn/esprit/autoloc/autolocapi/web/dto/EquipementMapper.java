package tn.esprit.autoloc.autolocapi.web.dto;


import org.mapstruct.Mapper;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {
    EquipementDTO toDto(Equipement equipement);
    Equipement fromDto(EquipementDTO dto);
    List<EquipementDTO> toDtoList(List<Equipement> equipements);
    List<Equipement> fromDtoList(List<EquipementDTO> dtos);
}