package com.example.Airbnb.models.readModels;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvailabilityReadModel {
    private Long id;

    private Long airbnbId;

    private Long bookingId;

    private LocalDate date;

    private boolean isAvailable;
}
