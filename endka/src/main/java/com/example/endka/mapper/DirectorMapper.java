package com.example.endka.mapper;


import com.example.endka.dto.DirectorDto;
import com.example.endka.model.Director;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DirectorMapper {
    DirectorDto toDto(Director director);
    Director toEntity(DirectorDto directorDto);
    List<DirectorDto> toDtoList(List<Director> directorEntityList);
}
