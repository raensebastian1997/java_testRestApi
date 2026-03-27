package com.ismarianto.warehouse.service.impl;

import com.ismarianto.warehouse.dto.SaleRequest;
import com.ismarianto.warehouse.exception.InsufficientStockException;
import com.ismarianto.warehouse.exception.ResourceNotFoundException;
import com.ismarianto.warehouse.model.Item;
import com.ismarianto.warehouse.model.Variant;
import com.ismarianto.warehouse.repository.ItemRepository;
import com.ismarianto.warehouse.repository.VariantRepository;
import com.ismarianto.warehouse.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SaleServiceImpl implements SaleService {
    private final ItemRepository itemRepository;
    private final VariantRepository variantRepository;

    @Override
    @Transactional
    public void sellItem(SaleRequest request) {
        if (request.getVariantId() != null) {
            Variant variant = variantRepository.findById(request.getVariantId())
                    .orElseThrow(() -> new ResourceNotFoundException("Variant not found"));
            if (variant.getStock() < request.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock for variant " + variant.getId());
            }
            variant.setStock(variant.getStock() - request.getQuantity());
            variantRepository.save(variant);
        } else if (request.getItemId() != null) {
            Item item = itemRepository.findById(request.getItemId())
                    .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
            if (item.hasVariants()) {
                throw new IllegalStateException("Item has variants, please specify variantId");
            }
            if (item.getStock() < request.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock for item " + item.getId());
            }
            item.setStock(item.getStock() - request.getQuantity());
            itemRepository.save(item);
        } else {
            throw new IllegalArgumentException("Either itemId or variantId must be provided");
        }
    }
}
