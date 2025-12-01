package com.example.endka.mapper;


import com.example.endka.dto.MovieDto;
import com.example.endka.model.Movie;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {GenreMapper.class, DirectorMapper.class})
public interface MovieMapper {
    MovieDto toDto(Movie movie);
    Movie toEntity(MovieDto movieDto);
    List<MovieDto> toDtoList(List<Movie> movieEntityList);
}
