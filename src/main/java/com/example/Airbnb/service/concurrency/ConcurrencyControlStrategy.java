package com.example.Airbnb.service.concurrency;

import com.example.Airbnb.models.Availability;

import java.time.LocalDate;
import java.util.List;

public interface ConcurrencyControlStrategy {
    void releaseLock(Long airbnbId, LocalDate checkInDate, LocalDate checkOutDate);

    List<Availability> lockAndCheckAvailability(Long airbnbId, LocalDate checkInDate, LocalDate checkOutDate, Long userId);

}

// TODO: Implement other strategies like optimistic locking, pessimistic locking, etc.