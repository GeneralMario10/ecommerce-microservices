package com.example.Catalog_Service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductRequest {
@NotBlank
    private String name;
private String description;
@NotNull
@Positive
private BigDecimal price;
@NotNull
private UUID categoryId;
//@NotNull
//private UUID vendorId;

}
