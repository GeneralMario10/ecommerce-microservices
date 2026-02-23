package com.example.Catalog_Service.mapper;

import com.example.Catalog_Service.dto.CreateCategoryRequest;
import com.example.Catalog_Service.dto.CreateProductRequest;
import com.example.Catalog_Service.entity.CategoryMarket;
import com.example.Catalog_Service.entity.Product;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-26T13:46:02+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.9 (Ubuntu)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public CreateCategoryRequest toDto(CategoryMarket category) {
        if ( category == null ) {
            return null;
        }

        CreateCategoryRequest createCategoryRequest = new CreateCategoryRequest();

        createCategoryRequest.setName( category.getName() );
        createCategoryRequest.setDescription( category.getDescription() );

        return createCategoryRequest;
    }

    @Override
    public CategoryMarket toEntity(CreateCategoryRequest request) {
        if ( request == null ) {
            return null;
        }

        CategoryMarket categoryMarket = new CategoryMarket();

        categoryMarket.setName( request.getName() );
        categoryMarket.setDescription( request.getDescription() );

        return categoryMarket;
    }

    @Override
    public CreateProductRequest toDto(Product product) {
        if ( product == null ) {
            return null;
        }

        CreateProductRequest createProductRequest = new CreateProductRequest();

        createProductRequest.setName( product.getName() );
        createProductRequest.setDescription( product.getDescription() );
        createProductRequest.setPrice( product.getPrice() );

        return createProductRequest;
    }

    @Override
    public Product toEntity(CreateProductRequest request) {
        if ( request == null ) {
            return null;
        }

        Product product = new Product();

        product.setName( request.getName() );
        product.setDescription( request.getDescription() );
        product.setPrice( request.getPrice() );

        return product;
    }
}
