package com.example.Airbnb.dtos;

import com.example.Airbnb.models.Booking;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateBookingRequest {
    @NotNull(message ="Airbnb ID is required")
    private Long airbnbId;

    @NotNull(message = "idempotency Key is required")
    private String idempotencyKey;

    @NotNull(message = "Booking Status is required")
    private Booking.BookingStatus bookingStatus;
}
