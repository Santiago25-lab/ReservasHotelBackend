package com.hotel.reservations.dto;

import com.hotel.reservations.model.ServiceType;

public class ServiceRequest {
    private ServiceType serviceType;

    public ServiceType getServiceType() {
        return serviceType;
    }

    public void setServiceType(ServiceType serviceType) {
        this.serviceType = serviceType;
    }
}
