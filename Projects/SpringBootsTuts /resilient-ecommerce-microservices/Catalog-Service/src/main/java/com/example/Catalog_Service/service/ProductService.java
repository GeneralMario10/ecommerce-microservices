package com.example.Catalog_Service.service;

import com.example.Catalog_Service.dto.CreateProductRequest;
import com.example.Catalog_Service.entity.Enum.ProductStatus;
import com.example.Catalog_Service.entity.Product;
import com.example.Catalog_Service.entity.Stock;
import com.example.Catalog_Service.mapper.ProductMapper;
import com.example.Catalog_Service.repository.CategoryRepository;
import com.example.Catalog_Service.repository.ProductRepository;
import com.example.Catalog_Service.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final StockRepository stockRepository;
    private final ProductMapper productMapper;
    public Product createProduct(CreateProductRequest reqProduct) {

        if (!categoryRepository.existsById(reqProduct.getCategoryId())) {
            throw new RuntimeException("This Category Not Found");
        }
        Product product=productMapper.toEntity(reqProduct);
        product.setStatus(ProductStatus.ACTIVE);
        product.setCreatedAt(LocalDateTime.now());

        Stock stock = new Stock();
        stock.setProduct(product);
        stock.setTotalQuantity(0);
        stock.setReservedQuantity(0);
        stock.setLastUpdated(LocalDateTime.now());
        product.setStock(stock);

        Product savedProduct =productRepository.save(product);


        return savedProduct;
    }
}
