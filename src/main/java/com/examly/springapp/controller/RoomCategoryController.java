package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService service;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody(required = false) RoomCategory rc) {
        if (rc == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(201).body(service.add(rc));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<RoomCategory> list = service.getAll();
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getById(id));
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Room category not found");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody RoomCategory rc) {
        return ResponseEntity.ok(service.update(id, rc));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {}

    @GetMapping("/page/{page}/{size}")
    public Page<RoomCategory> paginate(@PathVariable int page, @PathVariable int size) {
        return service.paginate(page, size);
    }
}
