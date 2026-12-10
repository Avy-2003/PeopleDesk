package com.peopledesk.identity_service.service;

import com.peopledesk.identity_service.entity.Shift;
import com.peopledesk.identity_service.repository.ShiftRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShiftService {

    private final ShiftRepository repository;

    public List<Shift> findAll() {
        return repository.findAll();
    }

    public Shift findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shift not found with id " + id));
    }

    public Shift create(Shift shift) {
        shift.setId(null);
        return repository.save(shift);
    }

    public Shift update(Long id, Shift shift) {
        findById(id);
        shift.setId(id);
        return repository.save(shift);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}