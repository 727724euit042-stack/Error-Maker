package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService service;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Room room) {
        return ResponseEntity.status(201).body(service.add(room));
    }

    @GetMapping
    public List<Room> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Room getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Room update(@PathVariable Long id, @RequestBody Room room) {
        return service.update(id, room);
    }

    @GetMapping("/category/{name}")
    public List<Room> getByCategory(@PathVariable String name) {
        return service.getByCategory(name);
    }

    @GetMapping("/number/{number}")
    public ResponseEntity<?> getByNumber(@PathVariable String number) {
        List<Room> list = service.getByNumber(number);
        if (list.isEmpty()) {
            return ResponseEntity.status(404).body("No room found with number: " + number);
        }
        return ResponseEntity.ok(list);
    }
}
