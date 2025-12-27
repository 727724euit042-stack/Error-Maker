package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Room;

public interface RoomService {
    Room add(Room room);
    List<Room> getAll();
    Room getById(Long id);
    Room update(Long id, Room room);
    List<Room> getByCategory(String name);
    List<Room> getByNumber(String number);
}
