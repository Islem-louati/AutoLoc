package tn.esprit.autoloc.autolocapi.web.dto;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    @Mapping(source = "client.idClient", target = "idClient")
    ReservationDTO toDto(Reservation reservation);

    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Reservation fromDto(ReservationDTO dto);

    List<ReservationDTO> toDtoList(List<Reservation> reservations);
    List<Reservation> fromDtoList(List<ReservationDTO> dtos);
}