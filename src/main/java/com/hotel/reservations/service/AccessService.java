package com.hotel.reservations.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AccessService {

    public String generateDigitalKey() {
        return UUID.randomUUID().toString();
    }
}
