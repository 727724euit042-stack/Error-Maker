package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepo repo;

    public Room add(Room room) {
        return repo.save(room);
    }

    public List<Room> getAll() {
        return repo.findAll();
    }

    public Room getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Room update(Long id, Room room) {
        Room existing = getById(id);
        existing.setRoomNumber(room.getRoomNumber());
        existing.setPricePerNight(room.getPricePerNight());
        existing.setAvailable(room.isAvailable());
        existing.setRoomCategory(room.getRoomCategory());
        return repo.save(existing);
    }

    public List<Room> getByCategory(String name) {
        return repo.findByRoomCategory_CategoryName(name);
    }

    public List<Room> getByNumber(String number) {
        return repo.findByRoomNumber(number);
    }
}
