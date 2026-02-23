package com.example.Vendor_Service.mapper;

import com.example.Vendor_Service.dto.CreateVendorRequest;
import com.example.Vendor_Service.model.Vendor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VendorMapper  {
public CreateVendorRequest toDto(Vendor vendor);
public Vendor toEntity(CreateVendorRequest vendorRequest);

}
