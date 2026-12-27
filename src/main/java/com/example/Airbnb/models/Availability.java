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
public class Availability extends BaseEntity{
    @Column(nullable = false)
    private Long airbnbId;
    //null if available
    private Long bookingId;

    @Column(nullable = false)
    private LocalDate date;
}
