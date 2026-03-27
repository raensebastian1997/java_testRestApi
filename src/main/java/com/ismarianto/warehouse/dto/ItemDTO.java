package com.ismarianto.warehouse.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class ItemDTO {
    private Long id;

    @NotBlank(message = "Name is wajib disi.")
    private String name;

    private String description;

    @Min(value = 0, message = "Price must be positive")
    private BigDecimal price;

    @Min(value = 0, message = "Stock must be non-negative")
    private Integer stock;

    private List<VariantDTO> variants;
}
