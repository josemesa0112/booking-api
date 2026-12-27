package io.github.josemesa0112.booking;

import java.time.LocalDateTime;

public record TimeSlot(LocalDateTime start, LocalDateTime end) {

    public TimeSlot {
        
        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("end must be after start");
        }
    }

    public boolean overlaps(TimeSlot other) {
        
        return end.isAfter(other.start) && start.isBefore(other.end);
    }

    public boolean contains(LocalDateTime moment) {
        
        return !moment.isBefore(start) && moment.isBefore(end);
    }
}