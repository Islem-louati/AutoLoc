package tn.esprit.autoloc.autolocapi.web.dto;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    @Mapping(source = "reservation.idReservation", target = "idReservation")
    ContratDTO toDto(Contrat contrat);

    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat fromDto(ContratDTO dto);

    List<ContratDTO> toDtoList(List<Contrat> contrats);
    List<Contrat> fromDtoList(List<ContratDTO> dtos);
}