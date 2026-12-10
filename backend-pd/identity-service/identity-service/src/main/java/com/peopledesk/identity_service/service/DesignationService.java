package com.peopledesk.identity_service.service;


import com.peopledesk.identity_service.entity.Designation;
import com.peopledesk.identity_service.repository.DesignationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DesignationService {

    private final DesignationRepository repository;

    public List<Designation> findAll() {
        return repository.findAll();
    }

    public List<Designation> findByDepartment(Long departmentId) {
        return repository.findByDepartmentId(departmentId);
    }

    public Designation findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Designation not found with id " + id));
    }

    public Designation create(Designation designation) {
        designation.setId(null);
        return repository.save(designation);
    }

    public Designation update(Long id, Designation designation) {
        findById(id);
        designation.setId(id);
        return repository.save(designation);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
