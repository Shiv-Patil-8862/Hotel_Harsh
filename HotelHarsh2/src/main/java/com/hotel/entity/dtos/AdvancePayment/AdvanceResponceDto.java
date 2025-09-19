package com.hotel.entity.dtos.AdvancePayment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdvanceResponceDto {

    private Long id;
    private Long userId;
    private Long hotelId;
    private double amount;
    private double remaining;
    private String description;
    private LocalDateTime createdAt;
}
