package com.example.Catalog_Service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@AllArgsConstructor
@Setter
@Getter
public class CategoryResponse {

    private UUID id;
    private String name;
    private String description;

}
