package com.triplea.InventoryManagementSystem.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//id unique identifier
    private Long id;
    @NotBlank(message = "Name is required")
    @Column(unique = true)
    private String name;
    @NotBlank(message = "sku is required")
    @Column(unique = true)
    private String sku;
    @NotBlank(message = "Description is required")
    private String description;
    @Positive(message = "Price must be greater than 0")
    private BigDecimal price;
    @Min(value = 0, message = "Stock quantity must be greater than 0")
    private Integer stockQuantity;
    private String imageUrl;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    private LocalDateTime expirationDate;
    @Column(name = "created_at")
    private final LocalDateTime createdAt=LocalDateTime.now();
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", sku='" + sku + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", stockQuantity=" + stockQuantity +
                ", imageUrl='" + imageUrl + '\'' +
                ", category=" + category +
                ", expirationDate=" + expirationDate +
                ", createdAT=" + createdAt +
                ", updatedAT=" + updatedAt +
                '}';
    }

}
