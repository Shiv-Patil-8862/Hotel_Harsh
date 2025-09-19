package com.hotel.entity.dtos.Payroll;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PayrollResponceDto {
    private Long id;
    private Long userId;
    private String userName;
    private Long hotelId;
    private String hotelName;
    private List<Long> advanceIds;
    private int month;
    private int year;
    private double grossSalary;
    private double basicSalary;
    private double allowances;
    private double netSalary;
    private double advancePayment;
    private double remainingAdvance;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
