package com.example.endka.service.impl;


import com.example.endka.dto.DirectorDto;
import com.example.endka.dto.GenreDto;
import com.example.endka.mapper.DirectorMapper;
import com.example.endka.model.Director;
import com.example.endka.repository.DirectorRepository;
import com.example.endka.service.DirectorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DirectorServiceImpl implements DirectorService {

    private final DirectorRepository directorRepository;
    private final DirectorMapper directorMapper;

    @Override
    public List<DirectorDto> getAll(){
        List<Director> directorEntityList = directorRepository.findAll();
        return directorMapper.toDtoList(directorEntityList);
    }

    @Override
    public DirectorDto getById(Long id){
        return directorMapper.toDto(directorRepository.findById(id).orElse(null));
    }

    @Override
    public DirectorDto addDirector(DirectorDto directorDto){
        Director directorEntity = directorMapper.toEntity(directorDto);
        return directorMapper.toDto(directorRepository.save(directorEntity));
    }

    @Override
    public DirectorDto updateDirector(Long id, DirectorDto directorDto){
        Director updateDirector = directorRepository.findById(id)
                .orElseThrow();
        updateDirector.setName(directorDto.getName());
        return directorMapper.toDto(directorRepository.save(updateDirector));
    }

    @Override
    public boolean deleteDirector(Long id){
        directorRepository.deleteById(id);
        Director director = directorRepository.findById(id).orElse(null);
        if (Objects.isNull(director)){
            return true;
        }
        return false;
    }
}
