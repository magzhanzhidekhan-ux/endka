package com.example.endka.service;

import com.example.endka.dto.DirectorDto;
import com.example.endka.model.Director;

import java.util.List;

public interface DirectorService {
    List<DirectorDto> getAll();
    DirectorDto getById(Long id);
    DirectorDto addDirector(DirectorDto directorDto);
    DirectorDto updateDirector(Long id, DirectorDto directorDto);
    boolean deleteDirector(Long id);
}
