package com.peopledesk.identity_service.controller;

import com.peopledesk.identity_service.entity.EmployeeDocument;
import com.peopledesk.identity_service.service.EmployeeDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee-documents")
@RequiredArgsConstructor
public class EmployeeDocumentController {

    private final EmployeeDocumentService service;

    @GetMapping
    public List<EmployeeDocument> getAll(@RequestParam(required = false) Long employeeId) {
        return employeeId == null ? service.findAll() : service.findByEmployee(employeeId);
    }

    @GetMapping("/{id}")
    public EmployeeDocument getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeDocument create(@RequestBody EmployeeDocument document) {
        return service.create(document);
    }

    @PutMapping("/{id}")
    public EmployeeDocument update(@PathVariable Long id, @RequestBody EmployeeDocument document) {
        return service.update(id, document);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}