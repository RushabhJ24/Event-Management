package com.practice.eventbooking.util;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class Utility {

    public String generateUniqueId(){
        return "EMS" + UUID.randomUUID().toString()
                .substring(0,12)
                .replace("-", "")
                .toUpperCase();
    }

}
