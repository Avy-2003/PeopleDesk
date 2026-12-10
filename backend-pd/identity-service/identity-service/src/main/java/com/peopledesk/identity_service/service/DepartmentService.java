package com.peopledesk.identity_service.service;

import com.peopledesk.identity_service.entity.Department;
import com.peopledesk.identity_service.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository repository;

    public List<Department> findAll() {
        return repository.findAll();
    }

    public Department findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id " + id));
    }

    public Department create(Department department) {
        department.setId(null);
        return repository.save(department);
    }

    public Department update(Long id, Department department) {
        findById(id);
        department.setId(id);
        return repository.save(department);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
