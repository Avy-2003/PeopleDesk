package com.peopledesk.identity_service.service;

import com.peopledesk.identity_service.entity.Role;
import com.peopledesk.identity_service.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository repository;

    public List<Role> findAll() {
        return repository.findAll();
    }

    public Role findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id " + id));
    }

    public Role create(Role role) {
        role.setId(null);
        return repository.save(role);
    }

    public Role update(Long id, Role role) {
        findById(id);
        role.setId(id);
        return repository.save(role);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}