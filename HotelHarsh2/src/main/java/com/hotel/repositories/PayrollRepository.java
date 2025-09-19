package com.hotel.repositories;

import com.hotel.entity.Payroll;
import com.hotel.entity.dtos.Payroll.PayrollResponceDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    boolean existsByUserIdAndMonthAndYear(Long userId,int month,int year);
    List<Payroll> findByHotelIdAndMonthAndYear(Long hotelId,int month,int year);

    List<Payroll> findByHotelId(Long hotelId);
}
