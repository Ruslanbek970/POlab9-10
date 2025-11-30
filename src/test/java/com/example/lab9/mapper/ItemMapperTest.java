package com.example.lab9.mapper;

import com.example.lab9.dto.ItemDto;
import com.example.lab9.model.Country;
import com.example.lab9.model.Item;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ItemMapperTest {

    private final ItemMapper mapper = Mappers.getMapper(ItemMapper.class);

    @Test
    void entityToDtoAndBack_andList() {
        Country manufacturer = new Country(2L, "USA", "US");
        Item item = new Item(10L, "Laptop", 1000, 5, manufacturer);

        ItemDto dto = mapper.toDto(item);
        assertNotNull(dto);
        assertEquals(item.getId(), dto.getId());
        assertEquals(item.getName(), dto.getName());
        assertEquals(item.getPrice(), dto.getPrice());
        assertEquals(item.getQuantity(), dto.getQuantity());
        assertEquals(manufacturer.getId(), dto.getManufacturer());

        Item entity = mapper.toEntity(dto);
        assertNotNull(entity);
        // manufacturer in entity should have id
        assertNotNull(entity.getManufacturer());
        assertEquals(dto.getManufacturer(), entity.getManufacturer().getId());

        List<ItemDto> list = mapper.toDtoList(List.of(item));
        assertEquals(1, list.size());
        assertEquals("Laptop", list.get(0).getName());
    }
}
