package com.example.Vendor_Service.model;


import com.example.Vendor_Service.model.Enum.VendorStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "vendors")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Vendor {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private UUID id;
@Column(nullable = false)
private String vendorName;
@Column(nullable = false,unique = true)
private String email;
private String password;
private String phone;
@Enumerated(EnumType.STRING)
private VendorStatus status;
private LocalDateTime createdAt;
private LocalDateTime updatedAt;

}
