package com.hotel.services.impl;

import com.hotel.Exception.ResourceNotFoundException;
import com.hotel.entity.AdvancePayment;
import com.hotel.entity.AppUser;
import com.hotel.entity.Hotel;
import com.hotel.entity.dtos.AdvancePayment.AdvanceRequestDto;
import com.hotel.entity.dtos.AdvancePayment.AdvanceResponceDto;
import com.hotel.repositories.AdvanceRepository;
import com.hotel.repositories.AppUserRepository;
import com.hotel.repositories.HotelRepository;
import com.hotel.services.AdvanceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AdvanceServiceImpl implements AdvanceService {

    private final AppUserRepository userRepository;
    private final HotelRepository hotelRepository;
    private final AdvanceRepository advanceRepository;
    @Override
    public AdvanceResponceDto createAdvance(AdvanceRequestDto requestDto) throws ResourceNotFoundException {
        AppUser user=userRepository.findById(requestDto.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id "+requestDto.getUserId()));
        Hotel hotel=hotelRepository.findById(requestDto.getHotelId())
                .orElseThrow(()-> new ResourceNotFoundException("Hotel not found with id "+requestDto.getHotelId()));
        AdvancePayment advancePayment=AdvancePayment.builder()
                .user(user)
                .hotel(hotel)
                .amount(requestDto.getAmount())
                .remaining(requestDto.getAmount())
                .description(requestDto.getDescription())
                .build();
        AdvancePayment saved=advanceRepository.save(advancePayment);
        return mapToResponce(saved);
    }

    @Override
    public List<AdvanceResponceDto> getAllAdvance() {
        return advanceRepository.findAll()
                .stream()
                .map(this::mapToResponce)
                .toList();
    }

    @Override
    public List<AdvanceResponceDto> getAllAdvanceWithHotelId(Long hotelId) {
        return advanceRepository.findByHotelId(hotelId)
                .stream()
                .map(this::mapToResponce)
                .toList();
    }

    @Override
    public int deleteAdvance(Long id) throws ResourceNotFoundException {
        AdvancePayment payment=advanceRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Advance payment not found with id "+id));
        if(payment==null){
            return 3;
        }
        advanceRepository.deleteById(id);
        return 1;
    }

    @Override
    public AdvanceResponceDto updateAdvance(Long id, AdvanceRequestDto requestDto) throws ResourceNotFoundException {
        AdvancePayment payment=advanceRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Advance payment not found with id "+id));
        AppUser user=userRepository.findById(requestDto.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id "+requestDto.getUserId()));
        Hotel hotel=hotelRepository.findById(requestDto.getHotelId())
                .orElseThrow(()-> new ResourceNotFoundException("Hotel not found with id "+requestDto.getHotelId()));
        payment.setUser(user);
        payment.setHotel(hotel);
        payment.setAmount(requestDto.getAmount());
        payment.setRemaining(requestDto.getRemaining());
        payment.setDescription(requestDto.getDescription());
        AdvancePayment saved=advanceRepository.save(payment);
        return mapToResponce(saved);
    }

    public AdvanceResponceDto mapToResponce(AdvancePayment payment){
        return AdvanceResponceDto.builder()
                .id(payment.getId())
                .userId(payment.getUser().getId())
                .hotelId(payment.getHotel().getId())
                .amount(payment.getAmount())
                .remaining(payment.getRemaining())
                .description(payment.getDescription())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
