package com.peopledesk.identity_service.service;

import com.peopledesk.identity_service.entity.Holiday;
import com.peopledesk.identity_service.repository.HolidayRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HolidayService {

    private final HolidayRepository repository;

    public List<Holiday> findAll() {
        return repository.findAll();
    }

    public Holiday findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Holiday not found with id " + id));
    }

    public Holiday create(Holiday holiday) {
        holiday.setId(null);
        return repository.save(holiday);
    }

    public Holiday update(Long id, Holiday holiday) {
        findById(id);
        holiday.setId(id);
        return repository.save(holiday);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}