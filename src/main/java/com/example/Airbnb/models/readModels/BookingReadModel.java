package com.example.Airbnb.models.readModels;

import com.example.Airbnb.models.Booking;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingReadModel {
    private Long id;

    private Long airbnbId;

    private Long userId;

    private double totalPrice;

    private Booking.BookingStatus bookingStatus;

    private String idempotencyKey;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

}
