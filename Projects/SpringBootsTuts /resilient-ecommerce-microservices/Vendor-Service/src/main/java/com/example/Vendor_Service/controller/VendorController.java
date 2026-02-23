package com.example.Vendor_Service.controller;


import com.example.Vendor_Service.dto.CreateVendorRequest;
import com.example.Vendor_Service.mapper.VendorMapper;
import com.example.Vendor_Service.model.Vendor;
import com.example.Vendor_Service.service.VendorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/vendors")
public class VendorController {
private final VendorService service;
//private final VendorMapper mapper;
 @PostMapping
public Vendor create(@Valid @RequestBody CreateVendorRequest req){
return service.createVendor(req);
}
@GetMapping("/{id}")
    public Vendor get(@PathVariable UUID id){
     return service.getVendor(id);
}

}
