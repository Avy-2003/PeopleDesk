package com.peopledesk.identity_service.controller;


import com.peopledesk.identity_service.entity.Designation;
import com.peopledesk.identity_service.service.DesignationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/designations")
@RequiredArgsConstructor
public class DesignationController {

    private final DesignationService service;

    @GetMapping
    public List<Designation> getAll(@RequestParam(required = false) Long departmentId) {
        return departmentId == null ? service.findAll() : service.findByDepartment(departmentId);
    }

    @GetMapping("/{id}")
    public Designation getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Designation create(@RequestBody Designation designation) {
        return service.create(designation);
    }

    @PutMapping("/{id}")
    public Designation update(@PathVariable Long id, @RequestBody Designation designation) {
        return service.update(id, designation);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}