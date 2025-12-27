package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    @Autowired
    private GuestService service;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Guest guest) {
        return ResponseEntity.status(201).body(service.add(guest));
    }

    @GetMapping
    public List<Guest> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Guest getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Guest update(@PathVariable Long id, @RequestBody Guest guest) {
        return service.update(id, guest);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getByPhone(@PathVariable String phone) {
        List<Guest> list = service.getByPhone(phone);
        if (list.isEmpty()) {
            return ResponseEntity.status(204)
                    .body("No guest found with phone: " + phone);
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/email/{email}")
    public List<Guest> getByEmail(@PathVariable String email) {
        return service.getByEmail(email);
    }
}
