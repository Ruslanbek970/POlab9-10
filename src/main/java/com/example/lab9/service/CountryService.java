package com.example.lab9.service;

import com.example.lab9.dto.CountryDto;
import com.example.lab9.mapper.CountryMapper;
import com.example.lab9.model.Country;
import com.example.lab9.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryService implements CountryServiceInterface {

    private final CountryRepository repository;
    private final CountryMapper mapper;

    public List<CountryDto> getAll() {
        return mapper.toDtoList(repository.findAll());
    }

    public CountryDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    public CountryDto create(CountryDto dto) {
        Country entity = mapper.toEntity(dto);
        Country saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    public CountryDto update(Long id, CountryDto dto) {
        Country entity = mapper.toEntity(dto);
        entity.setId(id);
        Country saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}
