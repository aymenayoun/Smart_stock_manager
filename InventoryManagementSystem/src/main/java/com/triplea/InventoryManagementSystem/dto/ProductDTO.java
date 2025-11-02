package com.triplea.InventoryManagementSystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductDTO {

    private Long id;
    private Long productId;
    private Long categoryId;
    private Long supplierId;

    private String name;

    private String sku;
    private String description;

    private BigDecimal price;

    private Integer stockQuantity;

    private String imageUrl;

    private LocalDateTime expirationDate;

    private final LocalDateTime createdAt=LocalDateTime.now();

    private LocalDateTime updatedAt;

}
