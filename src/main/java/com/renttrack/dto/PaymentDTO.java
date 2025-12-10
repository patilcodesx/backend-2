package com.renttrack.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDTO {
    private String id;
    private String tenantId;
    private String tenantName;
    private String propertyId;
    private String month;
    private String dueDate;
    private Double amount;
    private String status;
    private String paidDate;
    private String method;
    private String receiptUrl;
    private Long createdAt;
}