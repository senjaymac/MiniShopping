package com.BootCampAPI.MiniShopping.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    private Long id;

    @NotBlank(message = "Product name is required")
    @Schema(example = "Apple")
    private String name;

    @NotBlank(message = "Description is required")
    @Schema(example = "Fruits")
    private String description;

    @NotBlank(message = "Price is required")
    @Schema(example = "3")
    private Double price;

    @NotBlank(message = "Stock count is required")
    @Schema(example = "20")
    private Integer stock;
}
