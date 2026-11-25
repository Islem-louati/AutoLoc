package tn.esprit.autoloc.autolocapi.web.dto;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {
    AgenceDTO toDto(Agence agence);
    Agence fromDto(AgenceDTO agencedto);
    List<AgenceDTO> toDtoList(List<Agence> agences);
    List<Agence> fromDtoList(List<AgenceDTO> agencedtos);
}
