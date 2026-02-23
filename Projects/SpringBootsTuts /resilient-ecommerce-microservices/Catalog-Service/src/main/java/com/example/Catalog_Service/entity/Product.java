package com.example.Catalog_Service.entity;


import com.example.Catalog_Service.entity.Enum.ProductStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
@Id
    @GeneratedValue
    private UUID id;
@Column(nullable = false)
private String name;
    private String description;
    @Column(nullable = false)
    private BigDecimal price;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryMarket category;
    @OneToOne(mappedBy = "product",cascade = CascadeType.ALL)
    private Stock stock;
//    @Column(nullable = false)
//    private UUID vendorId;
@Enumerated(EnumType.STRING)
    private ProductStatus status;
private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
