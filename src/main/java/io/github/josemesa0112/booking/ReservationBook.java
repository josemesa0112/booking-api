package io.github.josemesa0112.booking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReservationBook {

    private final Map<String, List<Reservation>> bySpace = new HashMap<>();

    public List<Reservation> findBySpace(String spaceName) {
        // las reservas de ese espacio, o una lista vacía si no hay
        return List.copyOf(bySpace.getOrDefault(spaceName, List.of()));
    }

    public void add(Reservation reservation) {
        if (!isAvailable(reservation.spaceName(), reservation.slot())) {
            throw new IllegalStateException("space already booked for that time");
        }
        bySpace.computeIfAbsent(reservation.spaceName(), k -> new ArrayList<>())
            .add(reservation);
    }

    public boolean isAvailable(String spaceName, TimeSlot slot) {
        for (Reservation existing : findBySpace(spaceName)) {
            if (existing.slot().overlaps(slot)) {
                return false;
            }
        }
        return true;    
    }
}