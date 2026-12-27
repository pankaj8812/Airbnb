package com.example.Airbnb.service.concurrency;

import com.example.Airbnb.models.Availability;
import com.example.Airbnb.repositories.writes.AvailabilityWriteRepository;
import com.example.Airbnb.repositories.writes.BookingWriteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static com.example.Airbnb.repositories.reads.RedisReadRepository.AVAILABILITY_KEY_PREFIX;

@Repository
@RequiredArgsConstructor
public class RedisLockStrategy implements ConcurrencyControlStrategy{

    private static final String LOCK_KEY_PREFIX = "lock:availabiltiy:";
    private static final Duration LOCK_TIMEOUT = Duration.ofMinutes(2);

    private final RedisTemplate<String, String> redisTemplate;
    private final AvailabilityWriteRepository availabilityWriteRepository;

    @Override
    public void releaseLock(Long airbnbId, LocalDate checkInDate, LocalDate checkOutDate) {
        String lockKeykey = generateLockKey(airbnbId, checkInDate, checkOutDate);
        redisTemplate.delete(lockKeykey);
    }

    @Override
    public List<Availability> lockAndCheckAvailability(Long airbnbId, LocalDate checkInDate, LocalDate checkOutDate, Long userId) {

        Long bookedSlots = availabilityWriteRepository.countByAirbnbIdAndDateBetweenAndBookingIdIsNotNull(
                airbnbId, checkInDate, checkOutDate);

        if(bookedSlots > 0){
            throw new RuntimeException("Airbnb is not available for all the given dates. Please try again with different dates.");
        }

        String lockKey = generateLockKey(airbnbId, checkInDate, checkOutDate);
        String value = userId.toString();

        boolean lock = redisTemplate.opsForValue().setIfAbsent(lockKey, value, LOCK_TIMEOUT);

        if(!lock){
            throw new IllegalStateException("Failed to acquire booking for the given dates. Please try again.");
        }


        try{
            return availabilityWriteRepository.findByAirbnbIdAndDateBetween(airbnbId, checkInDate, checkOutDate);
        } catch (Exception e) {
            releaseLock(airbnbId, checkInDate, checkOutDate);
            throw new RuntimeException(e);
        }
    }

    private String generateLockKey(Long airbnbId, LocalDate checkInDate, LocalDate checkOutDate) {
        return LOCK_KEY_PREFIX + airbnbId + ":" + checkInDate + ":" + checkOutDate;
    }
}
