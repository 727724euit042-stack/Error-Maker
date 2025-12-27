package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Booking;
import com.examly.springapp.repository.BookingRepo;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepo repo;

    @Override
    public Booking add(Booking booking) {
        return repo.save(booking);
    }

    @Override
    public List<Booking> getAll() {
        return repo.findAll();
    }

    @Override
    public Booking getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Booking update(Long id, Booking booking) {
        Booking existing = repo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        return repo.save(existing);
    }
}
