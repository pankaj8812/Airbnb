package com.example.Airbnb.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
public class CreateBookingRequest {
    @NotNull(message ="Airbnb ID is required")
    private Long airbnbId;

    @NotNull(message = "User Id is required")
    private Long userId;

    @NotNull(message = "Check-in Date is required")
    private LocalDate checkInDate;

    @NotNull(message = "Check-out Date is required")
    private LocalDate checkOutDate;
}
