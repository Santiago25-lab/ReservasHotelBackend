package com.hotel.reservations.service;

import com.hotel.reservations.model.RoomType;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;

@Service
public class PricingService {

    public Double calculateRoomTotal(RoomType type, Double basePrice, LocalDate startDate, LocalDate endDate) {
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        if (days <= 0) days = 1; // Minimum 1 day charge
        
        Double multiplier = isHighSeason(startDate) ? 1.5 : 1.0;
        return basePrice * multiplier * days;
    }

    private boolean isHighSeason(LocalDate date) {
        Month month = date.getMonth();
        return month == Month.JUNE || month == Month.JULY || month == Month.AUGUST || month == Month.DECEMBER;
    }
}
