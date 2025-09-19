package com.hotel.entity.dtos.hotel;

import com.hotel.entity.AppUser;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class HotelResponseDto {
    private Long id;
    private String name;
    private String address;
    private String city;
    private String state;
    private String registrationNumber;
    private String gst;
    private String pincode;
    private boolean isDeleted;
    private String imageUrl;
    private AppUser user;
}
