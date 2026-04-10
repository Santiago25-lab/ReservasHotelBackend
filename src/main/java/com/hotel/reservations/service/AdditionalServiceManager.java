package com.hotel.reservations.service;

import com.hotel.reservations.model.AdditionalServiceItem;
import com.hotel.reservations.model.Reservation;
import com.hotel.reservations.model.ServiceType;
import org.springframework.stereotype.Service;

@Service
public class AdditionalServiceManager {

    public AdditionalServiceItem createServiceItem(ServiceType type) {
        Double price = switch (type) {
            case SPA -> 50.0;
            case BREAKFAST -> 15.0;
            case TRANSPORT -> 30.0;
        };
        return new AdditionalServiceItem(type, price);
    }
}
