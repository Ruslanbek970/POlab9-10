package com.example.lab9.service;

import com.example.lab9.dto.CountryDto;
import com.example.lab9.mapper.CountryMapper;
import com.example.lab9.model.Country;
import com.example.lab9.repository.CountryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CountryServiceTest {

    private CountryRepository repository;
    private CountryMapper mapper;
    private CountryService service;

    @BeforeEach
    void setUp() {
        repository = mock(CountryRepository.class);
        mapper = Mappers.getMapper(CountryMapper.class);
        service = new CountryService(repository, mapper);
    }

    @Test
    void getAll_returnsMappedDtos() {
        Country c1 = new Country(1L, "Kazakhstan", "KZ");
        when(repository.findAll()).thenReturn(List.of(c1));

        var result = service.getAll();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Kazakhstan", result.get(0).getName());
    }

    @Test
    void getById_found() {
        Country c = new Country(2L, "USA", "US");
        when(repository.findById(2L)).thenReturn(Optional.of(c));

        var dto = service.getById(2L);
        assertNotNull(dto);
        assertEquals("USA", dto.getName());
    }

    @Test
    void create_updatesAndReturns() {
        CountryDto dto = new CountryDto(null, "Testland", "TL");
        Country entity = mapper.toEntity(dto);
        Country saved = new Country(5L, entity.getName(), entity.getCode());
        when(repository.save(any())).thenReturn(saved);

        CountryDto out = service.create(dto);
        assertNotNull(out);
        assertEquals(5L, out.getId());
        assertEquals("Testland", out.getName());
    }

    @Test
    void update_setsIdAndSaves() {
        CountryDto dto = new CountryDto(null, "NewName", "NN");
        Country saved = new Country(7L, dto.getName(), dto.getCode());
        when(repository.save(any())).thenReturn(saved);

        CountryDto out = service.update(7L, dto);
        assertNotNull(out);
        assertEquals(7L, out.getId());
        assertEquals("NewName", out.getName());
    }

    @Test
    void delete_existing_returnsTrue() {
        when(repository.existsById(3L)).thenReturn(true);
        doNothing().when(repository).deleteById(3L);

        boolean ok = service.delete(3L);
        assertTrue(ok);
        verify(repository, times(1)).deleteById(3L);
    }

    @Test
    void delete_nonExisting_returnsFalse() {
        when(repository.existsById(99L)).thenReturn(false);
        boolean ok = service.delete(99L);
        assertFalse(ok);
        verify(repository, never()).deleteById(anyLong());
    }
}
