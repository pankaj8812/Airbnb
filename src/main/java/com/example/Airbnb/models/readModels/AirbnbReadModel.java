package com.example.Airbnb.models.readModels;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AirbnbReadModel {
    private Long id;

    private String name;

    private String description;

    private String location;

    private double pricePerNight;

    List<AvailabilityReadModel> availability;
}
