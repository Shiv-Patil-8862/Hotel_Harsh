package com.hotel.entity.dtos.Payroll;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PayrollRequestDto {

    private Long userId;
    private Long hotelId;
    private int month;
    private int year;
    private double allowances;
    private double advancePayment;
    private double remainingAdvance;
    private List<Long> advanceIds;
}
