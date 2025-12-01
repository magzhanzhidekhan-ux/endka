package com.example.endka.mapper;


import com.example.endka.dto.GenreDto;
import com.example.endka.model.Genre;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GenreMapper {
    GenreDto toDto(Genre genre);
    Genre toEntity(GenreDto genreDto);
    List<GenreDto> toDtoList(List<Genre> genreEntityList);
}
