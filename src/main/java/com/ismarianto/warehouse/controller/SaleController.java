package com.ismarianto.warehouse.controller;

import com.ismarianto.warehouse.dto.SaleRequest;
import com.ismarianto.warehouse.service.SaleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping
    public ResponseEntity<?> sell(@Valid @RequestBody SaleRequest request) {
        try {
            saleService.sellItem(request);
            return ResponseEntity.ok().body(
                    Map.of(
                            "message", "data list success"
                    )
            );

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    Map.of(
                            "message", "Failed to process sale",
                            "error", e.getMessage()
                    )
            );
        }
    }

    @GetMapping("/show")
    public List<?> getAllSales() {
//        return saleService.showAllSales();
        Map<String, Objects> map = new HashMap<>();
        return Collections.singletonList(ResponseEntity.ok(map));
    }
}
