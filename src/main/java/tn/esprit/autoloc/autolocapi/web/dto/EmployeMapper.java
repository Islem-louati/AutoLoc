package tn.esprit.autoloc.autolocapi.web.dto;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(source = "agence.idAgence", target = "idAgence")
    EmployeDTO toDto(Employe employe);

    @Mapping(target = "agence", ignore = true) // L'agence sera gérée manuellement si besoin
    Employe fromDto(EmployeDTO dto);

    List<EmployeDTO> toDtoList(List<Employe> employes);
    List<Employe> fromDtoList(List<EmployeDTO> dtos);
}