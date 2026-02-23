package com.example.Vendor_Service.service;

import com.example.Vendor_Service.dto.CreateVendorRequest;
import com.example.Vendor_Service.mapper.VendorMapper;
import com.example.Vendor_Service.model.Enum.VendorStatus;
import com.example.Vendor_Service.model.Vendor;
import com.example.Vendor_Service.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VendorService {
private final VendorRepository repo;
private final VendorMapper mapper;
public Vendor createVendor(CreateVendorRequest req){
if (repo.existsByEmail(req.getEmail())){
    throw new RuntimeException("Email Already exists");
}
Vendor vendor=mapper.toEntity(req);
vendor.setStatus(VendorStatus.ACTIVE);
vendor.setCreatedAt(LocalDateTime.now());
return repo.save(vendor);

}

public Vendor getVendor(UUID id){

    return repo.findById(id).orElseThrow(()->new RuntimeException("Vendor Not Found"));

}


}
