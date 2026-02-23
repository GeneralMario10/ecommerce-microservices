package com.example.Catalog_Service.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "stocks")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Stock {
@Id
    @GeneratedValue
    private UUID id;

@OneToOne
@JoinColumn(name = "product_id",nullable = false)
@JsonIgnore
private Product product;
private int totalQuantity;
private int reservedQuantity;
private LocalDateTime lastUpdated;

}
