package com.tecsup.petclinic.mapper;

import com.tecsup.petclinic.dtos.VisitDTO;
import com.tecsup.petclinic.entities.Visit;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueMappingStrategy;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "spring", nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
public interface VisitMapper {

    VisitMapper INSTANCE = Mappers.getMapper(VisitMapper.class);

    @Mapping(source = "petId", target = "pet.id")
    @Mapping(source = "visitDate", target = "visitDate")
    Visit mapToEntity(VisitDTO visitDTO);

    @Mapping(source = "pet.id", target = "petId")
    @Mapping(source = "visitDate", target = "visitDate")
    VisitDTO mapToDto(Visit visit);

    List<VisitDTO> mapToDtoList(List<Visit> visitList);

    List<Visit> mapToEntityList(List<VisitDTO> visitDTOList);

    default LocalDate stringToLocalDate(String date) {
        if (date == null || date.isEmpty()) return null;
        return LocalDate.parse(date);
    }

    default String localDateToString(LocalDate date) {
        if (date == null) return "";
        return date.toString();
    }
}