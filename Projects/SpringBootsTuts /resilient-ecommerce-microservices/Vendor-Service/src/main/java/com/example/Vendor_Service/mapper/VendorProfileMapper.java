package com.example.Vendor_Service.mapper;

import com.example.Vendor_Service.dto.CreateVendorProfileRequest;
import com.example.Vendor_Service.model.VendorProfile;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VendorProfileMapper {
public CreateVendorProfileRequest toDto(VendorProfile profile);
public VendorProfile toEntity(CreateVendorProfileRequest request);

}
