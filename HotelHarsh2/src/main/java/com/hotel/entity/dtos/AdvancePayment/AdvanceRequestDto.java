package com.hotel.entity.dtos.AdvancePayment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdvanceRequestDto {

    private Long userId;
    private Long hotelId;
    private double amount;
    private double remaining;
    private String description;
}
