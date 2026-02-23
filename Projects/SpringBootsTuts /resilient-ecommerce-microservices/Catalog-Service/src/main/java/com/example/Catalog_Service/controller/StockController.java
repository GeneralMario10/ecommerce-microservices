package com.example.Catalog_Service.controller;

import com.example.Catalog_Service.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
public class StockController {
    private final StockService stockService;
    @PostMapping("/{productId}/increase")
    public void increase(@PathVariable UUID productId,@RequestParam int quantity){
        stockService.increase(productId,quantity);

    }
    @PostMapping("/{productId}/reserve")
    public void reserve(@PathVariable UUID productId,@RequestParam int quantity){
        stockService.reserve(productId,quantity);

    }
    @PostMapping("/{productId}/release")
    public void release(@PathVariable UUID productId,@RequestParam int quantity){
        stockService.release(productId,quantity);

    }

}
