package com.example.Vendor_Service.repository;

import com.example.Vendor_Service.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface VendorRepository extends JpaRepository<Vendor, UUID> {
  boolean existsByEmail(String email);
  Optional<Vendor> findByEmail(String email);
}
