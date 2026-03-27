package com.ismarianto.warehouse.controller;

import com.ismarianto.warehouse.dto.ItemDTO;
import com.ismarianto.warehouse.service.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public ResponseEntity<?> getAllItems() {
        Map<String, Object> response = new HashMap<>();

        try {
            List<ItemDTO> items = itemService.getAllItems();

            response.put("status", "success");
            response.put("data", items);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch items");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getItemById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            ItemDTO item = itemService.getItemById(id);

            response.put("status", "success");
            response.put("data", item);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Item not found");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<?> createItem(@Valid @RequestBody ItemDTO itemDTO) {
        Map<String, Object> response = new HashMap<>();

        try {
            ItemDTO created = itemService.createItem(itemDTO);

            response.put("status", "success");
            response.put("message", "Item created successfully");
            response.put("data", created);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to create item");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateItem(
            @PathVariable Long id,
            @Valid @RequestBody ItemDTO itemDTO
    ) {
        Map<String, Object> response = new HashMap<>();

        try {
            ItemDTO updated = itemService.updateItem(id, itemDTO);

            response.put("status", "success");
            response.put("message", "Item updated successfully");
            response.put("data", updated);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to update item");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            itemService.deleteItem(id);

            response.put("status", "success");
            response.put("message", "Item deleted successfully");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to delete item");
            response.put("error", e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}