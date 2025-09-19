package com.hotel.repositories;

import com.hotel.entity.AdvancePayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AdvanceRepository extends JpaRepository<AdvancePayment, Long> {

    List<AdvancePayment> findByUserId(Long id);

    List<AdvancePayment> findByHotelId(Long hotelId);
}
