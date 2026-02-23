package com.example.Order_Service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@FeignClient(name = "Catalog-Service",url = "http://localhost:8081")
public interface CatalogClient {
    @PostMapping("/api/stock/{productId}/reserve")
    void reserveStock(@PathVariable UUID productId, @RequestParam int quantity);
    @PostMapping("/api/stock/{productId}/release")
    void releaseStock(@PathVariable UUID productId,@RequestParam int quantity);

}
