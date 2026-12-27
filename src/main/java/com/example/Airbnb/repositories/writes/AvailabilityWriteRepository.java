package com.example.Airbnb.repositories.writes;

import com.example.Airbnb.models.Availability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AvailabilityWriteRepository extends JpaRepository<Availability, Long> {

    List<Availability> findByBookingId(Long bookingId);

    List<Availability> findByAirbnbId(Long airbnbId);

    // SELECT * FROM availability WHERE airbnb_id = airbnbdId AND date BETWEEN startDate AND endDate;
    List<Availability> findByAirbnbIdAndDateBetween(Long airbnbId, LocalDate checkInDate, LocalDate checkOutDate);

    // SELECT COUNT(*) FROM availability WHERE airbnb_id = airbnbdId AND date BETWEEN startDate AND endDate AND booking_id IS NOT NULL;
    Long countByAirbnbIdAndDateBetweenAndBookingIdIsNotNull(Long airbnbId, LocalDate checkInDate, LocalDate checkOutDate);

    // UPDATE availability SET booking_id = bookingId where airbnb_id = airbnbId and date BETWEEN startDate AND endDate;
    @Modifying
    @Query("update Availability set booking_id = :bookingId where airbnb_id= :airbnbId and date between :checkInDate and :checkOutDate")
    void updateBookingIdByAirbnbIdAndDateBetween(Long bookingId, Long airbnbId, LocalDate checkInDate, LocalDate checkOutDate);
}
