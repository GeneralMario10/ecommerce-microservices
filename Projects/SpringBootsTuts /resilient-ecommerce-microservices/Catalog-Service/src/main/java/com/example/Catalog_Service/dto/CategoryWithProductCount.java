package com.example.Catalog_Service.dto;

import java.util.UUID;

public record CategoryWithProductCount(UUID id,String name,String description,Long count) {
}
