package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@Service
public class GuestServiceImpl implements GuestService {

    @Autowired
    private GuestRepo repo;

    public Guest add(Guest guest) {
        return repo.save(guest);
    }

    public List<Guest> getAll() {
        return repo.findAll();
    }

    public Guest getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Guest update(Long id, Guest guest) {
        Guest existing = getById(id);
        existing.setName(guest.getName());
        existing.setPhone(guest.getPhone());
        existing.setEmail(guest.getEmail());
        return repo.save(existing);
    }

    public List<Guest> getByPhone(String phone) {
        return repo.findByPhone(phone);
    }

    public List<Guest> getByEmail(String email) {
        return repo.findByEmail(email);
    }
}
