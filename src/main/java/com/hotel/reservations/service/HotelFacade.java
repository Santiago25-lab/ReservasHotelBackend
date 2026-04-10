package com.hotel.reservations.service;

import com.hotel.reservations.dto.InvoiceResponse;
import com.hotel.reservations.dto.ReservationRequest;
import com.hotel.reservations.dto.ReservationResponse;
import com.hotel.reservations.model.AdditionalServiceItem;
import com.hotel.reservations.model.Reservation;
import com.hotel.reservations.model.Room;
import com.hotel.reservations.model.ServiceType;
import com.hotel.reservations.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@Service
public class HotelFacade {

    private final RoomService roomService;
    private final PricingService pricingService;
    private final AdditionalServiceManager additionalServiceManager;
    private final BillingService billingService;
    private final AccessService accessService;
    private final ReservationRepository reservationRepository;

    @Autowired
    public HotelFacade(RoomService roomService, PricingService pricingService, 
                       AdditionalServiceManager additionalServiceManager, BillingService billingService, 
                       AccessService accessService, ReservationRepository reservationRepository) {
        this.roomService = roomService;
        this.pricingService = pricingService;
        this.additionalServiceManager = additionalServiceManager;
        this.billingService = billingService;
        this.accessService = accessService;
        this.reservationRepository = reservationRepository;
    }

    public ReservationResponse createReservation(ReservationRequest request) {
        Room availableRoom = roomService.findFirstAvailableRoom(request.getRoomType(), request.getStartDate(), request.getEndDate());
        
        if (availableRoom == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No rooms available for the selected dates and type.");
        }

        Double totalPrice = pricingService.calculateRoomTotal(availableRoom.getType(), availableRoom.getBasePrice(), request.getStartDate(), request.getEndDate());

        Reservation reservation = new Reservation();
        reservation.setGuestName(request.getGuestName());
        reservation.setGuestEmail(request.getGuestEmail());
        reservation.setStartDate(request.getStartDate());
        reservation.setEndDate(request.getEndDate());
        reservation.setRoom(availableRoom);
        reservation.setTotalPrice(totalPrice);
        reservation.setCheckedIn(false);
        reservation.setCheckedOut(false);

        Reservation savedReservation = reservationRepository.save(reservation);
        
        return new ReservationResponse(savedReservation.getId(), savedReservation.getGuestName(), "CONFIRMED", "Reservation successful", totalPrice);
    }

    public void addService(Long reservationId, ServiceType type) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation not found"));
        
        AdditionalServiceItem serviceItem = additionalServiceManager.createServiceItem(type);
        reservation.addService(serviceItem);
        reservationRepository.save(reservation);
    }

    public String performCheckIn(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation not found"));
        
        if (reservation.isCheckedIn()) {
            return reservation.getAccessKey();
        }

        String digitalKey = accessService.generateDigitalKey();
        reservation.setAccessKey(digitalKey);
        reservation.setCheckedIn(true);
        reservationRepository.save(reservation);
        
        return digitalKey;
    }

    public InvoiceResponse performCheckOut(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation not found"));
        
        if (!reservation.isCheckedIn()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot check out without checking in first");
        }
        
        reservation.setCheckedOut(true);
        reservationRepository.save(reservation);
        
        return billingService.generateInvoice(reservation);
    }
    
    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation not found"));
    }
}
