package com.hotel.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "payroll")
@Data
@Builder
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private AppUser user;

    @ManyToOne
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    private int month;
    private int year;
    private double grossSalary;
    private double basicSalary;
    private double allowances;
    private double advancePayment;
    private double remainingAdvance;

    @OneToMany
    @JoinTable(
            name = "payroll_advances",
            joinColumns = @JoinColumn(name = "payroll_id"),
            inverseJoinColumns = @JoinColumn(name = "advance_id")
    )
    private List<AdvancePayment> advances;


    private double netSalary;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updateAt;
}
