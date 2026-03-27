package com.ismarianto.warehouse.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class VariantDTO {
    private Long id;
    private Long itemId;

    @NotBlank(message = "Size is required")
    private String size;

    private String color;

    @Min(value = 0, message = "Price must be positive")
    private BigDecimal price;

    @Min(value = 0, message = "Stock must be non-negative")
    private Integer stock;
}
