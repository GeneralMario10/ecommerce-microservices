package com.example.Vendor_Service.controller;

import com.example.Vendor_Service.dto.CreateVendorProfileRequest;
import com.example.Vendor_Service.model.VendorProfile;
import com.example.Vendor_Service.service.VendorProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/vendors/{vendorId}/profile")
@RequiredArgsConstructor
public class VendorProfileController {
private final VendorProfileService service;
@PostMapping
    public VendorProfile create(@PathVariable UUID vendorId, @RequestBody CreateVendorProfileRequest req){
    return service.createVendorProfile(vendorId,req);
}
}
