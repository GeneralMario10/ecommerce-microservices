package com.example.Vendor_Service.service;

import com.example.Vendor_Service.dto.CreateVendorProfileRequest;
import com.example.Vendor_Service.mapper.VendorProfileMapper;
import com.example.Vendor_Service.model.VendorProfile;
import com.example.Vendor_Service.repository.VendorProfileRepository;
import com.example.Vendor_Service.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VendorProfileService {
private final VendorProfileRepository repo;
private final VendorProfileMapper mapper;
public VendorProfile createVendorProfile(UUID id, CreateVendorProfileRequest profile){
    if (repo.existsById(id)){
        throw new RuntimeException("Vendor Not Found");
    }
    VendorProfile vendorProfile=mapper.toEntity(profile);
    vendorProfile.setVendorId(id);
    return repo.save(vendorProfile);
}

}
