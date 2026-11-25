package tn.esprit.autoloc.autolocapi.web.dto;


import org.mapstruct.Mapper;
import tn.esprit.autoloc.autolocapi.domain.Client;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientDTO toDto(Client client);
    Client fromDto(ClientDTO dto);
    List<ClientDTO> toDtoList(List<Client> clients);
    List<Client> fromDtoList(List<ClientDTO> dtos);
}