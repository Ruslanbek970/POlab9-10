package com.example.lab9.service;

import com.example.lab9.dto.ItemDto;
import com.example.lab9.mapper.ItemMapper;
import com.example.lab9.model.Item;
import com.example.lab9.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService implements ItemServiceInterface {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    public List<ItemDto> getAll() {
        return itemMapper.toDtoList(itemRepository.findAll());
    }

    public ItemDto getById(Long id) {
        return itemRepository.findById(id).map(itemMapper::toDto).orElse(null);
    }

    public ItemDto create(ItemDto dto) {
        Item entity = itemMapper.toEntity(dto);
        Item saved = itemRepository.save(entity);
        return itemMapper.toDto(saved);
    }

    public ItemDto update(Long id, ItemDto dto) {
        Item entity = itemMapper.toEntity(dto);
        entity.setId(id);
        Item saved = itemRepository.save(entity);
        return itemMapper.toDto(saved);
    }

    public boolean delete(Long id) {
        if (!itemRepository.existsById(id)) return false;
        itemRepository.deleteById(id);
        return true;
    }
}
