package com.peopledesk.identity_service.controller;

import com.peopledesk.identity_service.entity.Holiday;
import com.peopledesk.identity_service.service.HolidayService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/holidays")
@RequiredArgsConstructor
public class HolidayController {

    private final HolidayService service;

    @GetMapping
    public List<Holiday> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Holiday getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Holiday create(@RequestBody Holiday holiday) {
        return service.create(holiday);
    }

    @PutMapping("/{id}")
    public Holiday update(@PathVariable Long id, @RequestBody Holiday holiday) {
        return service.update(id, holiday);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
