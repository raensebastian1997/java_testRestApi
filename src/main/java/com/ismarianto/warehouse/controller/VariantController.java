package com.ismarianto.warehouse.controller;

import com.ismarianto.warehouse.dto.VariantDTO;
import com.ismarianto.warehouse.service.VariantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/items/{itemId}/variants")
public class VariantController {

    private VariantController(VariantService variantService) {
        this.variantService = variantService;
    }

    private final VariantService variantService;

    @GetMapping
    public ResponseEntity<?> getVariants(@PathVariable Long itemId) {
        Map<String, Object> response = new HashMap<>();

        try {
            List<VariantDTO> variants = variantService.getVariantsByItem(itemId);

            response.put("status", "success");
            response.put("data", variants);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to get variants");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/{variantId}")
    public ResponseEntity<?> getVariantById(@PathVariable Long variantId) throws Exception{
        Map<String, Object> response = new HashMap<>();

        try {
            VariantDTO variant = variantService.getVariantById(variantId);

            response.put("status", "success");
            response.put("data", variant);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Variant not found");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<?> createVariant(
            @PathVariable Long itemId,
            @Valid @RequestBody VariantDTO variantDTO
    ) {
        Map<String, Object> response = new HashMap<>();

        try {
            VariantDTO created = variantService.createVariant(itemId, variantDTO);

            response.put("status", "success");
            response.put("message", "Variant created successfully");
            response.put("data", created);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to create variant");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{variantId}")
    public ResponseEntity<?> updateVariant(
            @PathVariable Long variantId,
            @Valid @RequestBody VariantDTO variantDTO
    ) {
        Map<String, Object> response = new HashMap<>();

        try {
            VariantDTO updated = variantService.updateVariant(variantId, variantDTO);

            response.put("status", "success");
            response.put("message", "Variant updated successfully");
            response.put("data", updated);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to update variant");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/{variantId}")
    public ResponseEntity<?> deleteVariant(@PathVariable Long variantId) {
        Map<String, Object> response = new HashMap<>();

        try {
            variantService.deleteVariant(variantId);

            response.put("status", "success");
            response.put("message", "Variant deleted successfully");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to delete variant");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}