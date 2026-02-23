package com.example.Catalog_Service.service;

import com.example.Catalog_Service.entity.Stock;
import com.example.Catalog_Service.repository.StockRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StockService {
    private final StockRepository repository;

    public void increase(UUID id,int quantity){
        Stock stock=repository.findByProductId(id).orElseThrow(()-> new RuntimeException("Stock Not Found"));
        stock.setTotalQuantity(stock.getTotalQuantity()+quantity);
        stock.setLastUpdated(LocalDateTime.now());
        repository.save(stock);

    }
    public void reserve(UUID id,int quantity){
        Stock stock=getStock(id);

        int available=stock.getTotalQuantity()-stock.getReservedQuantity();
        if (quantity>available){
            throw new ArithmeticException("insuffucuent stock");
        }

        stock.setReservedQuantity(stock.getReservedQuantity()+quantity);
        stock.setLastUpdated(LocalDateTime.now());
        repository.save(stock);
    }
    public void release(UUID id,int quantity){
        Stock stock=getStock(id);
        if (stock.getReservedQuantity()<quantity){
            throw new RuntimeException("Error Quantity > Reerved");
        }
        stock.setReservedQuantity(stock.getReservedQuantity()-quantity);
        stock.setLastUpdated(LocalDateTime.now());
        repository.save(stock);
    }

    private Stock getStock(UUID id){
        return repository.findByProductId(id).orElseThrow(()-> new RuntimeException("Stock Not Found"));
    }

}
