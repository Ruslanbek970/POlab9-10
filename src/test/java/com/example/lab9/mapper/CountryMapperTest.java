package com.example.lab9.mapper;

import com.example.lab9.dto.CountryDto;
import com.example.lab9.model.Country;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CountryMapperTest {

    private final CountryMapper mapper = Mappers.getMapper(CountryMapper.class);

    @Test
    void entityToDtoAndBack_andList() {
        Country country = new Country(1L, "Kazakhstan", "KZ");

        CountryDto dto = mapper.toDto(country);
        assertNotNull(dto);
        assertEquals(country.getId(), dto.getId());
        assertEquals(country.getName(), dto.getName());
        assertEquals(country.getCode(), dto.getCode());

        Country entity = mapper.toEntity(dto);
        assertNotNull(entity);
        assertEquals(dto.getId(), entity.getId());
        assertEquals(dto.getName(), entity.getName());
        assertEquals(dto.getCode(), entity.getCode());

        List<CountryDto> listDto = mapper.toDtoList(List.of(country));
        assertNotNull(listDto);
        assertEquals(1, listDto.size());
        assertEquals("Kazakhstan", listDto.get(0).getName());
    }
}
