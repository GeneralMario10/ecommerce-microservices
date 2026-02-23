package com.example.Vendor_Service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "vendor_profiles")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class VendorProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    @Column(nullable = false,unique = true)
    private UUID vendorId;
    private String businessName;
    private String address;
    private String taxNumber;
    private Double rating;
}
