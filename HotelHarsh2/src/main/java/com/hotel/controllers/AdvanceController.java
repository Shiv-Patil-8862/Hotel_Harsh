package com.hotel.controllers;

import com.hotel.Exception.ResourceNotFoundException;
import com.hotel.entity.dtos.AdvancePayment.AdvanceRequestDto;
import com.hotel.services.AdvanceService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
@RequestMapping("/api/advance")
public class AdvanceController {

    private final AdvanceService advanceService;

    @PostMapping("/create-advance")
    public ResponseEntity<?> createAdvance(@RequestBody AdvanceRequestDto requestDto) throws ResourceNotFoundException {
        advanceService.createAdvance(requestDto);
        return ResponseEntity.ok("Advance payment create successfully");
    }

    @GetMapping("/get-all-advance-payment")
    public ResponseEntity<?> getAllAdvancePayment(){
        return ResponseEntity.ok(advanceService.getAllAdvance());
    }

    @GetMapping("/get-all-advance-with-hotelId")
    public ResponseEntity<?> getAdvanceWithHotelId(@RequestParam Long hotelId) throws ResourceNotFoundException {
        return ResponseEntity.ok(advanceService.getAllAdvanceWithHotelId(hotelId));
    }

    @DeleteMapping("/delete-advance")
    public ResponseEntity<?> deleteAdvance(@RequestParam Long advanceId) throws ResourceNotFoundException {
        int result= advanceService.deleteAdvance(advanceId);
        return result==3
                ?ResponseEntity.status(HttpStatus.NOT_FOUND).body("Advance payment is not found")
                :ResponseEntity.ok("Advance payment delete successfully");
    }

    @PutMapping("/update-advance")
    public ResponseEntity<?> updateAdvance(@RequestParam Long advanceId,
                                           @RequestBody AdvanceRequestDto requestDto) throws ResourceNotFoundException {
        return ResponseEntity.ok(advanceService.updateAdvance(advanceId,requestDto));
    }
}
