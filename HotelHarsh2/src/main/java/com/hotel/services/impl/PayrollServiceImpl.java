package com.hotel.services.impl;

import com.hotel.Exception.ResourceNotFoundException;
import com.hotel.entity.AdvancePayment;
import com.hotel.entity.AppUser;
import com.hotel.entity.Hotel;
import com.hotel.entity.Payroll;
import com.hotel.entity.dtos.Payroll.PayrollRequestDto;
import com.hotel.entity.dtos.Payroll.PayrollResponceDto;
import com.hotel.repositories.AdvanceRepository;
import com.hotel.repositories.AppUserRepository;
import com.hotel.repositories.HotelRepository;
import com.hotel.repositories.PayrollRepository;
import com.hotel.services.PayrollService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class PayrollServiceImpl implements PayrollService {

    private final AppUserRepository userRepository;
    private final PayrollRepository payrollRepository;
    private final HotelRepository hotelRepository;
    private final AdvanceRepository advanceRepository;

    @Override
    public PayrollResponceDto createPayroll(PayrollRequestDto requestDto) throws ResourceNotFoundException {
        AppUser user=userRepository.findById(requestDto.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("Employee is not found with id "+requestDto.getUserId()));

        Hotel hotel=hotelRepository.findById(requestDto.getHotelId())
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id "+requestDto.getHotelId()));

        List<AdvancePayment> advances = advanceRepository.findAllById(requestDto.getAdvanceIds());

        if(payrollRepository.existsByUserIdAndMonthAndYear(user.getId(),
                requestDto.getMonth(),
                requestDto.getYear())){
            throw new IllegalStateException("Payroll already created for this employee in "
                    + requestDto.getMonth() + "/" + requestDto.getYear());
        }

        double basicSalary=user.getSalary();

        double grossSalary = basicSalary + requestDto.getAllowances();

        double netSalary=grossSalary;

        for (AdvancePayment adv : advances) {
            if (adv.getRemaining() <= 0) continue;

            if (netSalary >= adv.getRemaining()) {
                netSalary -= adv.getRemaining();
                adv.setRemaining(0.0);
            } else {
                adv.setRemaining(adv.getRemaining() - netSalary);
                netSalary = 0.0;
                break;
            }
        }
        double totalAdvanceDeducted = grossSalary - netSalary;

        double remainingAdvance = advances.stream()
                .mapToDouble(AdvancePayment::getRemaining)
                .sum();

        Payroll payroll=Payroll.builder()
                .user(user)
                .hotel(hotel)
                .advances(advances)
                .month(requestDto.getMonth())
                .year(requestDto.getYear())
                .grossSalary(grossSalary)
                .advancePayment(totalAdvanceDeducted)
                .basicSalary(basicSalary)
                .allowances(requestDto.getAllowances())
                .netSalary(netSalary)
                .remainingAdvance(remainingAdvance)
                .build();
        Payroll saved=payrollRepository.save(payroll);
        advanceRepository.saveAll(advances);
        return mapToResponce(saved);
    }

    @Override
    public List<PayrollResponceDto> getAllPayrolls() {
          return payrollRepository.findAll()
                  .stream()
                  .map(this::mapToResponce)
                  .toList();
    }

    @Override
    public int deletePayroll(Long id) throws ResourceNotFoundException {
        Payroll payroll=payrollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payroll not found with id "+id));
        if(payroll==null) return 3;
        payrollRepository.deleteById(id);
        return 1;
    }

    @Override
    public List<PayrollResponceDto> getPayrollsWithHotelId(Long hotelId) throws ResourceNotFoundException {
           return payrollRepository.findByHotelId(hotelId)
                   .stream()
                   .map(this::mapToResponce)
                   .toList();
    }

    @Override
    public List<PayrollResponceDto> getAllPayrollsWithMonthAndYear(Long hotelId, int month, int year) {
        return payrollRepository.findByHotelIdAndMonthAndYear(hotelId,month,year)
                .stream()
                .map(this::mapToResponce)
                .toList();
    }

    @Override
    public PayrollResponceDto updatePayroll(Long id, PayrollRequestDto requestDto) throws ResourceNotFoundException {
        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payroll not found with id " + id));

        AppUser user = userRepository.findById(requestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + requestDto.getUserId()));

        Hotel hotel = hotelRepository.findById(requestDto.getHotelId())
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id " + requestDto.getHotelId()));
        double basicSalary=user.getSalary();
        double grossSalary = basicSalary + requestDto.getAllowances();
        double netSalary = grossSalary;

        List<AdvancePayment> advances = advanceRepository.findAllById(requestDto.getAdvanceIds());

        for (AdvancePayment adv : advances) {
            if (adv.getRemaining() <= 0) continue;

            if (netSalary >= adv.getRemaining()) {
                netSalary -= adv.getRemaining();
                adv.setRemaining(0.0);
            } else {
                adv.setRemaining(adv.getRemaining() - netSalary);
                netSalary = 0.0;
                break;
            }
        }

        double totalAdvanceDeducted = grossSalary - netSalary;
        double remainingAdvance = advances.stream()
                .mapToDouble(AdvancePayment::getRemaining)
                .sum();

        payroll.setUser(user);
        payroll.setHotel(hotel);
        payroll.setMonth(requestDto.getMonth());
        payroll.setYear(requestDto.getYear());
        payroll.setBasicSalary(basicSalary);
        payroll.setAllowances(requestDto.getAllowances());
        payroll.setGrossSalary(grossSalary);
        payroll.setNetSalary(netSalary);
        payroll.setAdvancePayment(totalAdvanceDeducted);
        payroll.setAdvances(advances);
        payroll.setRemainingAdvance(remainingAdvance);
        payroll.setUpdateAt(LocalDateTime.now());

        Payroll saved = payrollRepository.save(payroll);
        advanceRepository.saveAll(advances);

        return PayrollResponceDto.builder()
                .id(saved.getId())
                .userId(saved.getUser().getId())
                .userName(saved.getUser().getName())
                .hotelId(saved.getHotel().getId())
                .hotelName(saved.getHotel().getName())
                .advanceIds(saved.getAdvances().stream()
                        .map(AdvancePayment::getId)
                        .toList())
                .month(saved.getMonth())
                .year(saved.getYear())
                .basicSalary(saved.getBasicSalary())
                .allowances(saved.getAllowances())
                .grossSalary(saved.getGrossSalary())
                .netSalary(saved.getNetSalary())
                .advancePayment(totalAdvanceDeducted)
                .remainingAdvance(remainingAdvance)
                .createdAt(saved.getCreatedAt())
                .updatedAt(saved.getUpdateAt())
                .build();
    }





    private PayrollResponceDto mapToResponce(Payroll payroll) {
        double grossSalary = payroll.getBasicSalary() + payroll.getAllowances();
        double netSalary = payroll.getNetSalary();
        double totalAdvanceDeducted = grossSalary - netSalary;
        double remainingAdvance = payroll.getAdvances()
                .stream()
                .mapToDouble(AdvancePayment::getRemaining)
                .sum();

        return PayrollResponceDto.builder()
                .id(payroll.getId())
                .userId(payroll.getUser().getId())
                .userName(payroll.getUser().getName())
                .hotelId(payroll.getHotel().getId())
                .hotelName(payroll.getHotel().getName())
                .advanceIds(payroll.getAdvances().stream().map(AdvancePayment::getId).toList())
                .month(payroll.getMonth())
                .year(payroll.getYear())
                .basicSalary(payroll.getBasicSalary())
                .allowances(payroll.getAllowances())
                .grossSalary(grossSalary)
                .netSalary(netSalary)
                .advancePayment(totalAdvanceDeducted)
                .remainingAdvance(remainingAdvance)
                .createdAt(payroll.getCreatedAt())
                .updatedAt(payroll.getUpdateAt())
                .build();
    }
}
