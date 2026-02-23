package com.example.Catalog_Service.repository;


import com.example.Catalog_Service.dto.CategoryWithProductCount;
import com.example.Catalog_Service.entity.CategoryMarket;
import org.hibernate.annotations.Generated;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
//import com.example.Catalog_Service.entity.Category;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryMarket, UUID> {
    boolean existsByName(String name);
  @Query("""
SELECT c.name,c.description from CategoryMarket c WHERE c.active=true AND c.name= :name
""")
CategoryMarket findActiveCategoryMarket ( String name);
@Query("""
SELECT new com.example.Catalog_Service.dto.CategoryWithProductCount(c.id,c.name,c.description,COUNT(p))
from CategoryMarket c
LEFT JOIN c.products p

""")
  List<CategoryWithProductCount> findCategoryStats();
Optional<CategoryMarket> findByName(String name);
}
