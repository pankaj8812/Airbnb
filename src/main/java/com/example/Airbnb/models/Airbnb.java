package com.example.Airbnb.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Airbnb extends BaseEntity{
    private String name;
    private String description;
    private String location;
    @Column(nullable = false)
    private Long pricePerNight;
}
