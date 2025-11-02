package com.triplea.InventoryManagementSystem.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.triplea.InventoryManagementSystem.enums.TransactionStatus;
import com.triplea.InventoryManagementSystem.enums.TransactionType;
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
public class TransactionDTO {

    private Long id;
    private Integer totalProducts;
    private BigDecimal totalPrice;

    private TransactionType transactionType;

    private TransactionStatus status;
    private String description;

    private  LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private UserDTO user;

    private ProductDTO product;

    private SupplierDTO supplier;


}
