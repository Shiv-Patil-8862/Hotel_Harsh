package com.hotel.controllers;

import com.hotel.Exception.ResourceNotFoundException;
import com.hotel.entity.dtos.Payroll.PayrollRequestDto;
import com.hotel.entity.dtos.Payroll.PayrollResponceDto;
import com.hotel.services.PayrollService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
@RequestMapping("/api/payroll")
public class PayrollController {
    private final PayrollService payrollService;

    @PostMapping("/create-payroll")
    public ResponseEntity<?> createPayroll(@RequestBody PayrollRequestDto requestDto) {
        try{
            return ResponseEntity.ok(payrollService.createPayroll(requestDto));
        }catch (IllegalStateException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }catch (ResourceNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/get-all-payrolls")
    public ResponseEntity<List<PayrollResponceDto>> getAllPayroll(){
        return ResponseEntity.ok(payrollService.getAllPayrolls());
    }

    @GetMapping("/get-by-payroll-with-hotelId")
    public ResponseEntity<?> getPayrollWithHotelId(@RequestParam Long HotelId) throws ResourceNotFoundException {
        return ResponseEntity.ok(payrollService.getPayrollsWithHotelId(HotelId));
    }

    @GetMapping("/get-by-payroll-with-hotel-month-year")
    public ResponseEntity<List<PayrollResponceDto>> getAllPayrollsWithHotelAndMonthAndYear(
            @RequestParam Long hotelId,
            @RequestParam int month,
            @RequestParam int year){
        return ResponseEntity.ok(payrollService.getAllPayrollsWithMonthAndYear(hotelId,month,year));
    }

    @DeleteMapping("/delete-payroll")
    public ResponseEntity<?> deletePayroll(@RequestParam Long payrollId) throws ResourceNotFoundException {
        int result=payrollService.deletePayroll(payrollId);
        return result==3
                ?ResponseEntity.status(HttpStatus.NOT_FOUND).body("Payroll is not found")
                :ResponseEntity.status(HttpStatus.OK).body("Payroll deleted Successfully");
    }

    @PutMapping("/update-payroll")
    public ResponseEntity<?> updatePayroll(
            @RequestParam Long payrollId,
            @RequestBody PayrollRequestDto requestDto) throws ResourceNotFoundException {
        return ResponseEntity.ok(payrollService.updatePayroll(payrollId,requestDto));
    }

}
