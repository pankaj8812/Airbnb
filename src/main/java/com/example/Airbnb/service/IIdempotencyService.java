package com.example.Airbnb.service;

import com.example.Airbnb.models.Booking;

import java.util.Optional;

public interface IIdempotencyService {
    boolean isIdempotencyKeyUsed(String idempotencyKey);

    Optional<Booking> findBookingByIdempotencyKey(String idempotencyKey;

}
