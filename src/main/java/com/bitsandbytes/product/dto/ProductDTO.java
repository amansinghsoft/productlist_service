package com.bitsandbytes.product.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(
        name = "Product",
        description = "It holds product information"
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Long CategoryId;
}
