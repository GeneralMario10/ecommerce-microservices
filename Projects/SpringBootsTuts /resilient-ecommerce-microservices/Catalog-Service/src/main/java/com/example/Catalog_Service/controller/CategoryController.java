package com.example.Catalog_Service.controller;

import com.example.Catalog_Service.dto.CategoryResponse;
import com.example.Catalog_Service.dto.CreateCategoryRequest;
import com.example.Catalog_Service.entity.CategoryMarket;
import com.example.Catalog_Service.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
private final CategoryService service;
@PostMapping
 public CategoryMarket createCategory(@Valid @RequestBody CreateCategoryRequest category){
    return service.createCategory(category);

}
@GetMapping
    public CategoryResponse getCategoryByName(@RequestParam String name){
    return service.getCategoryByName(name);
}

}
