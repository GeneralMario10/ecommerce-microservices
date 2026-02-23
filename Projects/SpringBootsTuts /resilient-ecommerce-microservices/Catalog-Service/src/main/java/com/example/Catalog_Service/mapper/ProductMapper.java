package com.example.Catalog_Service.mapper;

import com.example.Catalog_Service.dto.CreateCategoryRequest;
import com.example.Catalog_Service.dto.CreateProductRequest;
import com.example.Catalog_Service.entity.CategoryMarket;
import com.example.Catalog_Service.entity.Product;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    public CreateCategoryRequest toDto(CategoryMarket category);
public CategoryMarket toEntity(CreateCategoryRequest request);
public CreateProductRequest toDto(Product product);
public Product toEntity(CreateProductRequest request);

}
