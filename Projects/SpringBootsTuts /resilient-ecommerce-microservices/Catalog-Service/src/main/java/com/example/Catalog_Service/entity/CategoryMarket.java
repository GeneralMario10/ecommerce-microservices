package com.example.Catalog_Service.entity;

import com.example.Catalog_Service.entity.Enum.ProductStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
//@Table(name="categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "categories")
public class CategoryMarket {
@Id
@GeneratedValue
private UUID id;
@Column(nullable = false,unique = true)
private String name;
private String description;
private boolean active =false;
@Enumerated(value = EnumType.STRING)
private ProductStatus productStatus;
private LocalDateTime createdAt;
private LocalDateTime updatedAt;
@OneToMany(mappedBy = "category")
private List<Product> products;


}
