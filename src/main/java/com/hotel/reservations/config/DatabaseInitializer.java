package com.hotel.reservations.config;

import com.hotel.reservations.model.Room;
import com.hotel.reservations.model.RoomType;
import com.hotel.reservations.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DatabaseInitializer {

    @Bean
    CommandLineRunner initDatabase(RoomRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        new Room(RoomType.SINGLE, 100.0),
                        new Room(RoomType.SINGLE, 100.0),
                        new Room(RoomType.SINGLE, 100.0),
                        new Room(RoomType.SINGLE, 100.0),
                        new Room(RoomType.SINGLE, 100.0),
                        new Room(RoomType.DOUBLE, 150.0),
                        new Room(RoomType.DOUBLE, 150.0),
                        new Room(RoomType.DOUBLE, 150.0),
                        new Room(RoomType.DOUBLE, 150.0),
                        new Room(RoomType.DOUBLE, 150.0),
                        new Room(RoomType.SUITE, 250.0),
                        new Room(RoomType.SUITE, 250.0),
                        new Room(RoomType.SUITE, 250.0),
                        new Room(RoomType.SUITE, 250.0),
                        new Room(RoomType.SUITE, 250.0)
                ));
            }
        };
    }
}
