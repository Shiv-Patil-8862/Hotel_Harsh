package com.hotel.services.impl;


import com.hotel.entity.AppUser;
import com.hotel.entity.dtos.UserResponse;
import com.hotel.repositories.AppUserRepository;
import com.hotel.services.AppUserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService {

    private final BCryptPasswordEncoder passwordEncoder;
    private final AppUserRepository userRepository;

    private final ImageUploadService imageUploadService;

    @Override
    public AppUser saveUser(AppUser user, MultipartFile file) throws IOException {
        Map<String, String> imageMap;
        try {
            if (file != null && !file.isEmpty()) {
                imageMap = imageUploadService.uploadHotelImage(file);
            } else {
                ClassPathResource imgFile = new ClassPathResource("static/superadmin2.jpg");
                imageMap = imageUploadService.uploadUserImage(imgFile.getFile());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        user.setImagePublicId(imageMap.get("publicId"));
        user.setImageUrl(imageMap.get("url"));
        return userRepository.save(user);
    }

    @Override
    public UserResponse getAppUser(Long id) {
        AppUser user = getSingleUser(id);
        if (user != null && !user.getIsDeleted()) {
            UserResponse response = new UserResponse();
            response.setId(user.getId());
            response.setName(user.getName());
            response.setAddress(user.getAddress());
            response.setUsername(user.getUsername());
            response.setPassword(user.getPassword()); // Optional: you may want to exclude this
            response.setContact(user.getContact());
            response.setImageUrl(user.getImageUrl());
            response.setIsDeleted(user.getIsDeleted());
            response.setCreatedAt(user.getCreatedAt());
            response.setUpdatedAt(user.getUpdatedAt());
            response.setRole(user.getRole());

            return response;
        }
        return null;
    }


    @Override
    public List<UserResponse> getAllAppUsers(Long id) {
        List<AppUser> users = userRepository.getAppUserByHotel_Id(id);
        return users.stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    private UserResponse mapToUserResponse(AppUser user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setAddress(user.getAddress());
        response.setUsername(user.getUsername());
        // response.setPassword(user.getPassword()); // Omit for security
        response.setContact(user.getContact());
        response.setEmail(user.getEmail());
        response.setDateOfJoining(user.getDateOfJoining());
        response.setImageUrl(user.getImageUrl());
        response.setSalary(user.getSalary());
//        response.setIsMultiFactor(user.getIsMultiFactor());
//        response.setIsUserLoggedIn(user.getIsUserLoggedIn());
        response.setIsDeleted(user.getIsDeleted());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        response.setRole(user.getRole());

        return response;
    }


    @Override
    public AppUser updateAppUser(AppUser user, MultipartFile file) throws IOException {
        AppUser appUser = getSingleUser(user.getId());

        if(appUser!=null){
            Map<String, String> imageMap;
            try {
                if (file != null && !file.isEmpty()) {
                    imageUploadService.deleteImage(appUser.getImagePublicId());
                    imageMap = imageUploadService.uploadUserImage(file);
                    appUser.setImageUrl(imageMap.get("url"));
                    appUser.setImagePublicId(imageMap.get("publicId"));
                }
//                else {
//                    ClassPathResource imgFile = new ClassPathResource("static/superadmin2.jpg");
//                    imageMap = imageUploadService.uploadUserImage(imgFile.getFile());
//                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            appUser.setName(user.getName());
            appUser.setContact(user.getContact());
            appUser.setAddress(user.getAddress());
            appUser.setUsername(user.getUsername());

            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                appUser.setPassword(passwordEncoder.encode(user.getPassword()));
            }
            appUser.setEmail(user.getEmail());
            appUser.setDateOfJoining(user.getDateOfJoining());
            appUser.setSalary(user.getSalary());

            return userRepository.save(appUser);
        }
        return null;
    }

    @Override
    public boolean deleteUserById(Long userId) {
        Optional<AppUser> userOpt=userRepository.findById(userId);
        if(userOpt.isEmpty()){
            return false;
        }

        if(userOpt.get().getUsername().equals("superadmin.com") || userOpt.get().getRole().getRoleName().toLowerCase().equals("manager")){
            return false;
        }

        try{
            imageUploadService.deleteImage(userOpt.get().getImagePublicId());
        }
        catch (Exception ex){
            throw new RuntimeException("User Image delete failed");
        }
        userRepository.deleteById(userId);
        return true;
    }

//    @Override
//    public Boolean softDeleteUser(UUID id) {
//        AppUser user = getSingleUser(id);
//        if(user!=null && !user.getIsDeleted()){
//            user.setIsDeleted(true);
//            userRepository.save(user);
//            return true;
//        }
//        return false;
//    }

//    @Override
//    public Boolean retrieveUser(UUID id) {
//        AppUser user = getSingleUser(id);
//        if(user!=null && user.getIsDeleted()){
//            user.setIsDeleted(true);
//            userRepository.save(user);
//            return true;
//        }
//        return false;
//    }

//    @Override
//    public List<AppUser> getAllSoftDeletedUser() {
//        return userRepository.getAppUserByIsDeletedTrue();
//    }


    private AppUser getSingleUser(Long id){
        Optional<AppUser> user = userRepository.findById(id);
        return user.orElse(null);
    }
}
