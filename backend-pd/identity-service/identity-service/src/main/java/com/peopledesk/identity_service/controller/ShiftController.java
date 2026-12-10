package com.peopledesk.identity_service.controller;

import com.peopledesk.identity_service.entity.Shift;
import com.peopledesk.identity_service.service.ShiftService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shifts")
@RequiredArgsConstructor
public class ShiftController {

    private final ShiftService service;

    @GetMapping
    public List<Shift> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Shift getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Shift create(@RequestBody Shift shift) {
        return service.create(shift);
    }

    @PutMapping("/{id}")
    public Shift update(@PathVariable Long id, @RequestBody Shift shift) {
        return service.update(id, shift);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}