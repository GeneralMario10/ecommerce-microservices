package com.example.Catalog_Service.repository;

import com.example.Catalog_Service.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface StockRepository extends JpaRepository<Stock, UUID> {
Optional<Stock> findByProductId(UUID id);

}
