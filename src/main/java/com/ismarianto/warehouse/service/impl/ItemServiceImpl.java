package com.ismarianto.warehouse.service.impl;

import com.ismarianto.warehouse.dto.ItemDTO;
import com.ismarianto.warehouse.dto.VariantDTO;
import com.ismarianto.warehouse.exception.ResourceNotFoundException;
import com.ismarianto.warehouse.model.Item;
import com.ismarianto.warehouse.model.Variant;
import com.ismarianto.warehouse.repository.ItemRepository;
import com.ismarianto.warehouse.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;

    @Override
    public List<ItemDTO> getAllItems() {
        return itemRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ItemDTO getItemById(Long id) {
        Item item = findItemById(id);
        return convertToDTO(item);
    }

    @Override
    @Transactional
    public ItemDTO createItem(ItemDTO itemDTO) {
        Item item = new Item();
        updateItemFromDTO(item, itemDTO);
        item = itemRepository.save(item);
        return convertToDTO(item);
    }

    @Override
    @Transactional
    public ItemDTO updateItem(Long id, ItemDTO itemDTO) {
        Item item = findItemById(id);
        updateItemFromDTO(item, itemDTO);
        item = itemRepository.save(item);
        return convertToDTO(item);
    }

    @Override
    @Transactional
    public void deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Item not found with id: " + id);
        }
        itemRepository.deleteById(id);
    }

    private Item findItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
    }

    private void updateItemFromDTO(Item item, ItemDTO dto) {
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());
        item.setStock(dto.getStock());
    }

    private ItemDTO convertToDTO(Item item) {
        ItemDTO dto = new ItemDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setPrice(item.getPrice());
        dto.setStock(item.getStock());
        if (item.hasVariants()) {
            dto.setVariants(item.getVariants().stream()
                    .map(this::convertVariantToDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    private VariantDTO convertVariantToDTO(Variant variant) {
        VariantDTO dto = new VariantDTO();
        dto.setId(variant.getId());
        dto.setItemId(variant.getItem().getId());
        dto.setSize(variant.getSize());
        dto.setColor(variant.getColor());
        dto.setPrice(variant.getPrice());
        dto.setStock(variant.getStock());
        return dto;
    }
}
