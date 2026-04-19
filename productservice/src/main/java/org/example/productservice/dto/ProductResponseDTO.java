package org.example.productservice.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductResponseDTO {
    private Long id;
    private String name;
    private int price;
    private int stockQuantity;
}
