package com.example.lab9.service;

import com.example.lab9.dto.ItemDto;
import com.example.lab9.mapper.ItemMapper;
import com.example.lab9.model.Country;
import com.example.lab9.model.Item;
import com.example.lab9.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ItemServiceTest {

    private ItemRepository repository;
    private ItemMapper mapper;
    private ItemService service;

    @BeforeEach
    void setUp() {
        repository = mock(ItemRepository.class);
        mapper = Mappers.getMapper(ItemMapper.class);
        service = new ItemService(repository, mapper);
    }

    @Test
    void getAll_returnsItems() {
        Country c = new Country(1L, "KZ", "KZ");
        Item i = new Item(1L, "Laptop", 1000, 5, c);
        when(repository.findAll()).thenReturn(List.of(i));

        var list = service.getAll();
        assertNotNull(list);
        assertEquals(1, list.size());
        assertEquals("Laptop", list.get(0).getName());
    }

    @Test
    void getById_found() {
        Country c = new Country(2L,"USA","US");
        Item i = new Item(2L, "Phone", 500, 10, c);
        when(repository.findById(2L)).thenReturn(Optional.of(i));

        ItemDto dto = service.getById(2L);
        assertNotNull(dto);
        assertEquals("Phone", dto.getName());
        assertEquals(2L, dto.getManufacturer());
    }

    @Test
    void create_savesAndReturns() {
        ItemDto dto = new ItemDto(null, "New", 10, 1, 1L);
        Item entity = mapper.toEntity(dto);
        Item saved = new Item(10L, entity.getName(), entity.getPrice(), entity.getQuantity(), entity.getManufacturer());
        when(repository.save(any())).thenReturn(saved);

        ItemDto out = service.create(dto);
        assertNotNull(out);
        assertEquals(10L, out.getId());
        assertEquals("New", out.getName());
    }

    @Test
    void update_setsIdAndSaves() {
        ItemDto dto = new ItemDto(null, "Updated", 20, 2, 1L);
        Item saved = new Item(11L, dto.getName(), dto.getPrice(), dto.getQuantity(), new Country(1L, null, null));
        when(repository.save(any())).thenReturn(saved);

        ItemDto out = service.update(11L, dto);
        assertNotNull(out);
        assertEquals(11L, out.getId());
        assertEquals("Updated", out.getName());
    }

    @Test
    void delete_existing_returnsTrue() {
        when(repository.existsById(4L)).thenReturn(true);
        doNothing().when(repository).deleteById(4L);

        boolean ok = service.delete(4L);
        assertTrue(ok);
        verify(repository).deleteById(4L);
    }

    @Test
    void itemManufacturer_manyToOne_behavior() {
        Country c = new Country(5L,"Japan","JP");
        Item item = new Item(20L, "Camera", 300, 3, c);
        when(repository.findById(20L)).thenReturn(Optional.of(item));

        ItemDto dto = service.getById(20L);
        assertNotNull(dto);
        assertEquals(5L, dto.getManufacturer());
    }
}
