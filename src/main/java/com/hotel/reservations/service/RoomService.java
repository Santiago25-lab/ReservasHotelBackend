package com.hotel.reservations.service;

import com.hotel.reservations.model.Room;
import com.hotel.reservations.model.RoomType;
import com.hotel.reservations.repository.ReservationRepository;
import com.hotel.reservations.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;

    @Autowired
    public RoomService(RoomRepository roomRepository, ReservationRepository reservationRepository) {
        this.roomRepository = roomRepository;
        this.reservationRepository = reservationRepository;
    }

    public List<Room> getAvailableRooms(LocalDate startDate, LocalDate endDate) {
        List<Room> allRooms = roomRepository.findAll();
        return allRooms.stream()
                .filter(room -> isRoomAvailable(room.getId(), startDate, endDate))
                .collect(Collectors.toList());
    }
    
    public Room findFirstAvailableRoom(RoomType type, LocalDate startDate, LocalDate endDate) {
        List<Room> rooms = roomRepository.findByType(type);
        return rooms.stream()
                .filter(r -> isRoomAvailable(r.getId(), startDate, endDate))
                .findFirst()
                .orElse(null);
    }

    private boolean isRoomAvailable(Long roomId, LocalDate startDate, LocalDate endDate) {
        return reservationRepository.findConflictingReservations(roomId, startDate, endDate).isEmpty();
    }
}
