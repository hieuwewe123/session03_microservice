package org.example.productservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductRequestDTO {

    @NotBlank(message = "Product name must not be blank")
    private String name;

    @Min(value = 1, message = "Price must be greater than 0")
    private int price;

    @Min(value = 0, message = "Stock must be >= 0")
    private int stockQuantity;
}
