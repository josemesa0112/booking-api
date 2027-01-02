package io.github.josemesa0112.booking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ReservationBook {

    private final Map<String, List<Reservation>> bySpace = new HashMap<>();
    private final Object lock = new Object();

    public List<Reservation> findBySpace(String spaceName) {
        synchronized (lock) {
            return List.copyOf(bySpace.getOrDefault(spaceName, List.of()));
        }
    }

    public void add(Reservation reservation) {
        synchronized (lock) {
            if (!isAvailable(reservation.spaceName(), reservation.slot())) {
                throw new IllegalStateException("space already booked for that time");
            }
            bySpace.computeIfAbsent(reservation.spaceName(), k -> new ArrayList<>())
                .add(reservation);
        }
        
    }

    public boolean isAvailable(String spaceName, TimeSlot slot) {
        return findBySpace(spaceName).stream()
            .noneMatch(existing -> existing.slot().overlaps(slot));
        
    }

    public List<String> findUsers(String spaceName) {
        return findBySpace(spaceName).stream()
            .map(Reservation :: userName)
            .distinct()
            .sorted()
            .toList();
    }

   public List<Reservation> findByUser(String spaceName, String userName) {
        return findBySpace(spaceName).stream()
                .filter(reservation -> reservation.userName().equals(userName))
                .toList();
    }

    public Optional<Reservation> findAt(String spaceName, LocalDateTime moment) {
        return findBySpace(spaceName).stream()
            .filter(reservation -> reservation.slot().contains(moment))
            .findFirst();
    }
}