package com.example.Airbnb.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking extends BaseEntity{
    @Column(nullable = false)
    private Long airbnbId;
    @Column(nullable = false)
    private Long userId;
    @Column(nullable = false)
    private BookingStatus bookingStatus = BookingStatus.PENDING;

    @Column(nullable = false)
    private double totalPrice;

    @Column(unique = true)
    private String idempotencyKey;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;


    public enum BookingStatus{
        PENDING, CONFIRMED, CANCELLED;
    }
}
