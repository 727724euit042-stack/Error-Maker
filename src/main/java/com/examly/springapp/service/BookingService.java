package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Booking;

public interface BookingService {

    Booking add(Booking booking);

    List<Booking> getAll();

    Booking getById(Long id);

    Booking update(Long id, Booking booking);
}
