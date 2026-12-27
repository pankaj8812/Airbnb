package com.example.Airbnb.service;

import com.example.Airbnb.dtos.CreateBookingRequest;
import com.example.Airbnb.dtos.UpdateBookingRequest;
import com.example.Airbnb.models.Airbnb;
import com.example.Airbnb.models.Availability;
import com.example.Airbnb.models.Booking;
import com.example.Airbnb.models.readModels.BookingReadModel;
import com.example.Airbnb.repositories.reads.redisWriteRepository;
import com.example.Airbnb.repositories.writes.AirbnbWriteRepository;
import com.example.Airbnb.repositories.writes.AvailabilityWriteRepository;
import com.example.Airbnb.repositories.writes.BookingWriteRepository;
import com.example.Airbnb.service.concurrency.ConcurrencyControlStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService implements IBookingService{

    private final AirbnbWriteRepository airbnbWriteRepository;
    private final BookingWriteRepository bookingWriteRepository;
    private final AvailabilityWriteRepository availabilityWriteRepository;
    private final ConcurrencyControlStrategy concurrencyControlStrategy;
    private final IIdempotencyService idempotencyService;

    @Override
    @Transactional
    public Booking createBooking(CreateBookingRequest createBookingRequest) {
        Airbnb airbnb = airbnbWriteRepository.findById(createBookingRequest.getAirbnbId())
                .orElseThrow( () -> new RuntimeException("Airbnb not Found"));

        if(createBookingRequest.getCheckInDate().isAfter(createBookingRequest.getCheckOutDate())){
            throw new RuntimeException("Check-in date must be before check-out date");
        }

        if(createBookingRequest.getCheckInDate().isBefore(LocalDate.now())){
            throw new RuntimeException("Check-in date must be today or in future");
        }

        List<Availability> availabilities = concurrencyControlStrategy.lockAndCheckAvailability(
                createBookingRequest.getAirbnbId(),
                createBookingRequest.getCheckInDate(),
                createBookingRequest.getCheckOutDate(),
                createBookingRequest.getUserId()
        );

        long nights = ChronoUnit.DAYS.between(createBookingRequest.getCheckInDate(),createBookingRequest.getCheckOutDate());

        double totalPrice = nights * airbnb.getPricePerNight();

        String idempotencyKey = UUID.randomUUID().toString();

        log.info("Creating booking for Airbnb {} with check-in date {} and check-out date {} and total price {} and idempotency key {}",
                airbnb.getId(), createBookingRequest.getCheckInDate(), createBookingRequest.getCheckOutDate(), totalPrice, idempotencyKey);


        Booking booking = Booking.builder()
                .airbnbId(createBookingRequest.getAirbnbId())
                .userId(createBookingRequest.getUserId())
                .checkInDate(createBookingRequest.getCheckInDate())
                .checkOutDate(createBookingRequest.getCheckOutDate())
                .idempotencyKey(idempotencyKey)
                .totalPrice(totalPrice)
                .bookingStatus(Booking.BookingStatus.PENDING)
                .build();

        booking = bookingWriteRepository.save(booking);

        redisWriteRepository.writeBookingReadModel(booking);

        return booking;
    }

    @Override
    public Booking updateBooking(UpdateBookingRequest updateBookingRequest) {

        Object booking  = idempotencyService.findBookingByIdempotencyKey(updateBookingRequest.getIdempotencyKey());

        if(booking != null){
            return (Booking) booking;

        }

        

        return null;
    }
}
