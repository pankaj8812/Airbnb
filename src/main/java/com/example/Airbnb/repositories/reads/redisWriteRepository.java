package com.example.Airbnb.repositories.reads;

import com.example.Airbnb.models.Booking;
import com.example.Airbnb.models.readModels.BookingReadModel;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import static com.example.Airbnb.repositories.reads.RedisReadRepository.BOOKING_KEY_PREFIX;

@Repository
@RequiredArgsConstructor
public class redisWriteRepository {

    private final RedisTemplate<String,String> redisTemplate;
    private final ObjectMapper objectMapper;


    private void writeBookingReadModel(Booking booking){

        BookingReadModel bookingReadModel = BookingReadModel.builder()
                .id(booking.getId())
                .airbnbId(booking.getAirbnbId())
                .checkOutDate(booking.getCheckInDate())
                .checkOutDate(booking.getCheckOutDate())
                .status(booking.getBookingStatus())
                .idempotencyKey(booking.getIdempotencyKey())
                .userId(booking.getUserId())
                .totalPrice(booking.getTotalPrice())
                .build();

        saveBookingReadModel(bookingReadModel);
    }

    private void saveBookingReadModel(BookingReadModel bookingReadModel) {
        String key = BOOKING_KEY_PREFIX + bookingReadModel.getId();

        String value = objectMapper.writeValueAsString(bookingReadModel);

        redisTemplate.opsForValue().set(key, value);
    }
}
