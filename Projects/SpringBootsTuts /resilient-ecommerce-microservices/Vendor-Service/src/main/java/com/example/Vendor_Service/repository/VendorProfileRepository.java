package com.example.Vendor_Service.repository;


import com.example.Vendor_Service.model.VendorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface VendorProfileRepository extends JpaRepository<VendorProfile,UUID> {

    Optional<VendorProfile> findByVendorId(UUID uuid);
}
