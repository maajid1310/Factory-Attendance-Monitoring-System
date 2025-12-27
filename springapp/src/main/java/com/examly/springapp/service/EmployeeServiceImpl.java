package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;

@Service
@Transactional   // ✅ VERY IMPORTANT
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public Employee save(Employee employee) {
        return repository.saveAndFlush(employee); // ✅ FORCE COMMIT
    }

    @Override
    public Employee getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Employee update(Long id, Employee emp) {
        emp.setId(id);
        return repository.saveAndFlush(emp); // ✅ FORCE UPDATE
    }

    @Override
    public List<Employee> getAll() {
        return repository.findAll();
    }
}
