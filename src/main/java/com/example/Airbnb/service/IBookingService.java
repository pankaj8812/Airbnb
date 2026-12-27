package com.example.Airbnb.service;

import com.example.Airbnb.dtos.CreateBookingRequest;
import com.example.Airbnb.dtos.UpdateBookingRequest;
import com.example.Airbnb.models.Booking;

public interface IBookingService {
    Booking createBooking(CreateBookingRequest createBookingRequest);

    Booking updateBooking(UpdateBookingRequest updateBookingRequest);

}
