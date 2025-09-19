package com.hotel.entity.dtos.orders;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDto {
    private Long hotelId;
    private List<Long> tableIds;
    private List<Long> chairIds;
    private List<OrderItemRequestDto> items;
}
