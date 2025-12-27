package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Employee;

public interface EmployeeService {
    Employee save(Employee employee);
    Employee getById(Long id);
    Employee update(Long id, Employee employee);
    List<Employee> getAll();
}
