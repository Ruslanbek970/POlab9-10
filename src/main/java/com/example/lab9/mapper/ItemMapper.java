package com.example.lab9.mapper;

import com.example.lab9.dto.ItemDto;
import com.example.lab9.model.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @Mapping(source = "manufacturer.id", target = "manufacturer")
    ItemDto toDto(Item item);

    @Mapping(source = "manufacturer", target = "manufacturer.id")
    Item toEntity(ItemDto dto);

    List<ItemDto> toDtoList(List<Item> items);

}
