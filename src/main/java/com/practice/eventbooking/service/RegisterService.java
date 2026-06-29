package com.practice.eventbooking.service;

import com.practice.eventbooking.dto.RegisterDto;
import com.practice.eventbooking.entity.AppUser;
import com.practice.eventbooking.repository.AppUserRepo;

public class RegisterService {
    private AppUserRepo appUserRepo;

    public RegisterService(AppUserRepo appUserRepo) {
        this.appUserRepo = appUserRepo;
    }

//    public String createUser(RegisterDto registerDto){
//        AppUser appUser = AppUser.builder().name(registerDto.getName())
//                .username(registerDto.getUsername())
//                .password()
//    }
}
