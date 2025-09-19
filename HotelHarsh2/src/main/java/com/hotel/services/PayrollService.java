package com.hotel.services;

import com.hotel.Exception.ResourceNotFoundException;
import com.hotel.entity.dtos.Payroll.PayrollRequestDto;
import com.hotel.entity.dtos.Payroll.PayrollResponceDto;

import java.util.List;
import java.util.UUID;

public interface PayrollService {

    PayrollResponceDto createPayroll(PayrollRequestDto payrollRequestDto) throws ResourceNotFoundException;
    List<PayrollResponceDto> getAllPayrolls();

    int deletePayroll(Long advanceId) throws ResourceNotFoundException;

    List<PayrollResponceDto> getPayrollsWithHotelId(Long hotelId) throws ResourceNotFoundException;

    List<PayrollResponceDto> getAllPayrollsWithMonthAndYear(Long hotelId,int month,int year);

    PayrollResponceDto updatePayroll(Long advanceId,PayrollRequestDto requestDto) throws ResourceNotFoundException;
}
