package com.hotel.services;

import com.hotel.Exception.ResourceNotFoundException;
import com.hotel.entity.dtos.AdvancePayment.AdvanceRequestDto;
import com.hotel.entity.dtos.AdvancePayment.AdvanceResponceDto;

import java.util.List;
import java.util.UUID;

public interface AdvanceService {

    AdvanceResponceDto createAdvance(AdvanceRequestDto requestDto) throws ResourceNotFoundException;

    List<AdvanceResponceDto> getAllAdvance();

    List<AdvanceResponceDto> getAllAdvanceWithHotelId(Long hotelId) throws ResourceNotFoundException;

    int deleteAdvance(Long hotelId) throws ResourceNotFoundException;

    AdvanceResponceDto updateAdvance(Long hotelId,AdvanceRequestDto requestDto) throws ResourceNotFoundException;
}
