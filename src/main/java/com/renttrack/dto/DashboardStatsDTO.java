package com.renttrack.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardStatsDTO {
    private Integer totalTenants;
    private Integer overdue;
    private String nextDueDate;
    private Double totalRevenue;
}