package com.renttrack.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TenantDTO {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String govtId;
    private String address;
    private String avatar;
    private String propertyId;
    private String propertyName;
    private Double rentAmount;
    private Double deposit;
    private String leaseStart;
    private String leaseEnd;
    private String status;
    private Long createdAt;
}