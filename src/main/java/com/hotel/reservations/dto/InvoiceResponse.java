package com.hotel.reservations.dto;

import java.util.List;

public class InvoiceResponse {
    private Long reservationId;
    private String guestName;
    private Double roomCharges;
    private List<ServiceChargeDTO> additionalServices;
    private Double totalAmount;

    // Getters and Setters
    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }
    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public Double getRoomCharges() { return roomCharges; }
    public void setRoomCharges(Double roomCharges) { this.roomCharges = roomCharges; }
    public List<ServiceChargeDTO> getAdditionalServices() { return additionalServices; }
    public void setAdditionalServices(List<ServiceChargeDTO> additionalServices) { this.additionalServices = additionalServices; }
    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public static class ServiceChargeDTO {
        private String serviceName;
        private Double price;

        public ServiceChargeDTO(String serviceName, Double price) {
            this.serviceName = serviceName;
            this.price = price;
        }

        public String getServiceName() { return serviceName; }
        public Double getPrice() { return price; }
    }
}
