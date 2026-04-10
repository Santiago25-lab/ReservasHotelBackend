package com.hotel.reservations.controller;

import com.hotel.reservations.dto.InvoiceResponse;
import com.hotel.reservations.dto.ReservationRequest;
import com.hotel.reservations.dto.ReservationResponse;
import com.hotel.reservations.dto.ServiceRequest;
import com.hotel.reservations.model.Reservation;
import com.hotel.reservations.model.Room;
import com.hotel.reservations.service.HotelFacade;
import com.hotel.reservations.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hotel")
public class HotelController {

    private final HotelFacade hotelFacade;
    private final RoomService roomService;

    @Autowired
    public HotelController(HotelFacade hotelFacade, RoomService roomService) {
        this.hotelFacade = hotelFacade;
        this.roomService = roomService;
    }

    @PostMapping("/reservar")
    public ResponseEntity<ReservationResponse> crearReserva(@Valid @RequestBody ReservationRequest request) {
        return ResponseEntity.ok(hotelFacade.createReservation(request));
    }

    @GetMapping("/disponibilidad")
    public ResponseEntity<List<Room>> consultarDisponibilidad(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(roomService.getAvailableRooms(startDate, endDate));
    }

    @PostMapping("/servicios/{reservaId}")
    public ResponseEntity<Void> agregarServicio(@PathVariable Long reservaId, @RequestBody ServiceRequest request) {
        hotelFacade.addService(reservaId, request.getServiceType());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/checkin/{reservaId}")
    public ResponseEntity<Map<String, String>> realizarCheckIn(@PathVariable Long reservaId) {
        String key = hotelFacade.performCheckIn(reservaId);
        return ResponseEntity.ok(Map.of("digitalKey", key));
    }

    @PutMapping("/checkout/{reservaId}")
    public ResponseEntity<InvoiceResponse> realizarCheckOut(@PathVariable Long reservaId) {
        return ResponseEntity.ok(hotelFacade.performCheckOut(reservaId));
    }

    @GetMapping("/reserva/{reservaId}")
    public ResponseEntity<Reservation> obtenerReserva(@PathVariable Long reservaId) {
        return ResponseEntity.ok(hotelFacade.getReservation(reservaId));
    }
}
