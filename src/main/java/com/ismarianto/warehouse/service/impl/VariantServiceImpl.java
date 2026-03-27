package com.ismarianto.warehouse.service.impl;

import com.ismarianto.warehouse.dto.VariantDTO;
import com.ismarianto.warehouse.exception.ResourceNotFoundException;
import com.ismarianto.warehouse.model.Item;
import com.ismarianto.warehouse.model.Variant;
import com.ismarianto.warehouse.repository.ItemRepository;
import com.ismarianto.warehouse.repository.VariantRepository;
import com.ismarianto.warehouse.service.VariantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VariantServiceImpl implements VariantService {
    private final VariantRepository variantRepository;
    private final ItemRepository itemRepository;

    @Override
    public List<VariantDTO> getVariantsByItem(Long itemId) {
        Item item = findItemById(itemId);
        return item.getVariants().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public VariantDTO getVariantById(Long id) {
        Variant variant = findVariantById(id);
        return convertToDTO(variant);
    }

    @Override
    @Transactional
    public VariantDTO createVariant(Long itemId, VariantDTO variantDTO) {
        Item item = findItemById(itemId);
        Variant variant = new Variant();
        variant.setItem(item);
        updateVariantFromDTO(variant, variantDTO);
        variant = variantRepository.save(variant);
        return convertToDTO(variant);
    }

    @Override
    @Transactional
    public VariantDTO updateVariant(Long id, VariantDTO variantDTO) {
        Variant variant = findVariantById(id);
        updateVariantFromDTO(variant, variantDTO);
        variant = variantRepository.save(variant);
        return convertToDTO(variant);
    }

    @Override
    @Transactional
    public void deleteVariant(Long id) {
        if (!variantRepository.existsById(id)) {
            throw new ResourceNotFoundException("Variant not found with id: " + id);
        }
        variantRepository.deleteById(id);
    }

    private Item findItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
    }

    private Variant findVariantById(Long id) {
        return variantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Variant not found with id: " + id));
    }

    private void updateVariantFromDTO(Variant variant, VariantDTO dto) {
        variant.setSize(dto.getSize());
        variant.setColor(dto.getColor());
        variant.setPrice(dto.getPrice());
        variant.setStock(dto.getStock());
    }

    private VariantDTO convertToDTO(Variant variant) {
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
