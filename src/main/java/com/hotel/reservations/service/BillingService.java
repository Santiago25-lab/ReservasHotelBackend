package com.hotel.reservations.service;

import com.hotel.reservations.dto.InvoiceResponse;
import com.hotel.reservations.model.Reservation;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BillingService {

    public InvoiceResponse generateInvoice(Reservation reservation) {
        InvoiceResponse invoice = new InvoiceResponse();
        invoice.setReservationId(reservation.getId());
        invoice.setGuestName(reservation.getGuestName());
        
        Double roomCharges = reservation.getTotalPrice();
        invoice.setRoomCharges(roomCharges);
        
        List<InvoiceResponse.ServiceChargeDTO> extraCharges = reservation.getServices().stream()
                .map(s -> new InvoiceResponse.ServiceChargeDTO(s.getType().name(), s.getPrice()))
                .collect(Collectors.toList());
        
        invoice.setAdditionalServices(extraCharges);
        
        Double extrasTotal = reservation.getServices().stream().mapToDouble(s -> s.getPrice()).sum();
        invoice.setTotalAmount(roomCharges + extrasTotal);
        
        return invoice;
    }
}
