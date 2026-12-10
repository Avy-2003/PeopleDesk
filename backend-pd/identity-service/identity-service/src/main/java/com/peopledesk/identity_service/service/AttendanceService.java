package com.peopledesk.identity_service.service;

import com.peopledesk.identity_service.entity.Attendance;
import com.peopledesk.identity_service.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository repository;

    public List<Attendance> findAll() {
        return repository.findAll();
    }

    public List<Attendance> findByEmployee(Long employeeId) {
        return repository.findByEmployeeId(employeeId);
    }

    public List<Attendance> findByDate(LocalDate date) {
        return repository.findByAttendanceDate(date);
    }

    public Attendance findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Attendance not found with id " + id));
    }

    public Attendance create(Attendance attendance) {
        attendance.setId(null);
        if (repository.findByEmployeeIdAndAttendanceDate(
                attendance.getEmployeeId(), attendance.getAttendanceDate()).isPresent()) {
            throw new IllegalArgumentException("Attendance already marked for this employee and date");
        }
        return repository.save(attendance);
    }

    public Attendance update(Long id, Attendance attendance) {
        findById(id);
        attendance.setId(id);
        return repository.save(attendance);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}