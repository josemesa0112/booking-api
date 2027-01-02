package io.github.josemesa0112.booking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.junit.jupiter.api.RepeatedTest;

class ReservationBookConcurrencyTest {

    @RepeatedTest(1000)
    void onlyOneReservationWinsTheSlot() throws InterruptedException {
        ReservationBook book = new ReservationBook();
        LocalDateTime start = LocalDateTime.of(2027, 1, 4, 10, 0);
        TimeSlot slot = new TimeSlot(start, start.plusHours(1));
        CountDownLatch go = new CountDownLatch(1);

        try (ExecutorService executor = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < 10; i++) {
                String user = "user-" + i;
                executor.submit(() -> {
                    go.await();
                    book.add(new Reservation("sala-1", user, slot));
                    return null;
                });
            }
            go.countDown();
        }

        assertEquals(1, book.findBySpace("sala-1").size());
    }
}