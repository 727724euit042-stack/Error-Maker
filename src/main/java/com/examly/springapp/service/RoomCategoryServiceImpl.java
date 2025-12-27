package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    @Autowired
    private RoomCategoryRepo repo;

    public RoomCategory add(RoomCategory rc) {
        return repo.save(rc);
    }

    public List<RoomCategory> getAll() {
        return repo.findAll();
    }

    public RoomCategory getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public RoomCategory update(Long id, RoomCategory rc) {
        RoomCategory existing = getById(id);
        existing.setCategoryName(rc.getCategoryName());
        return repo.save(existing);
    }

    public Page<RoomCategory> paginate(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
