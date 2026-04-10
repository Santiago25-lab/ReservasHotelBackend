package com.hotel.reservations.dto;

public class ReservationResponse {
    private Long id;
    private String guestName;
    private String status;
    private String message;
    private Double totalPrice;

    public ReservationResponse() {}

    public ReservationResponse(Long id, String guestName, String status, String message, Double totalPrice) {
        this.id = id;
        this.guestName = guestName;
        this.status = status;
        this.message = message;
        this.totalPrice = totalPrice;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
}
