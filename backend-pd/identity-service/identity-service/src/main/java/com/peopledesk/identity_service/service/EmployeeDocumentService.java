package com.peopledesk.identity_service.service;

import com.peopledesk.identity_service.entity.EmployeeDocument;
import com.peopledesk.identity_service.repository.EmployeeDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeDocumentService {

    private final EmployeeDocumentRepository repository;

    public List<EmployeeDocument> findAll() {
        return repository.findAll();
    }

    public List<EmployeeDocument> findByEmployee(Long employeeId) {
        return repository.findByEmployeeId(employeeId);
    }

    public EmployeeDocument findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found with id " + id));
    }

    public EmployeeDocument create(EmployeeDocument document) {
        document.setId(null);
        return repository.save(document);
    }

    public EmployeeDocument update(Long id, EmployeeDocument document) {
        findById(id);
        document.setId(id);
        return repository.save(document);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
