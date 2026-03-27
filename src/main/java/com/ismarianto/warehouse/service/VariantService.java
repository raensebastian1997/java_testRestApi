package com.ismarianto.warehouse.service;

import com.ismarianto.warehouse.dto.VariantDTO;
import java.util.List;

public interface VariantService {
    List<VariantDTO> getVariantsByItem(Long itemId);
    VariantDTO getVariantById(Long id);
    VariantDTO createVariant(Long itemId, VariantDTO variantDTO);
    VariantDTO updateVariant(Long id, VariantDTO variantDTO);
    void deleteVariant(Long id);
}
