package com.example.Vendor_Service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CreateVendorRequest {
@NotBlank
    private String vendorName;
@Email
@NotBlank
private String email;
private String password;
private String phone;







}
