package com.example.Catalog_Service.service;

import com.example.Catalog_Service.dto.CategoryResponse;
import com.example.Catalog_Service.dto.CreateCategoryRequest;
import com.example.Catalog_Service.entity.CategoryMarket;
import com.example.Catalog_Service.mapper.ProductMapper;
import com.example.Catalog_Service.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CategoryService {
private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;
public CategoryMarket createCategory(CreateCategoryRequest reqCategory){
    if(categoryRepository.existsByName(reqCategory.getName())){
        throw new RuntimeException("This Category is Already Existed");
    }
    CategoryMarket category=productMapper.toEntity(reqCategory);
    category.setCreatedAt(LocalDateTime.now());
    category.setActive(true);
    return categoryRepository.save(category);

}
public CategoryResponse getCategoryByName(String name){
   CategoryMarket categoryMarket =categoryRepository.findByName(name).orElseThrow(()->new RuntimeException("This Category Not found"));
   CategoryResponse response=new CategoryResponse(categoryMarket.getId(), categoryMarket.getName(), categoryMarket.getDescription());
   return response;
}

}
