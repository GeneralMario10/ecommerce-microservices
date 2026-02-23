package com.example.Catalog_Service.controller;


import com.example.Catalog_Service.dto.CreateProductRequest;
import com.example.Catalog_Service.entity.Product;
import com.example.Catalog_Service.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;
  @PostMapping
 public  Product createProduct(@Valid @RequestBody CreateProductRequest product){
     return service.createProduct(product);
 }

}
