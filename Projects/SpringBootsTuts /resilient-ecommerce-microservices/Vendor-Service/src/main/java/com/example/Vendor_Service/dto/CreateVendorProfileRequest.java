package com.example.Vendor_Service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CreateVendorProfileRequest {
 @NotBlank
private String businessName;
private String address;
private String taxNumber;

}
