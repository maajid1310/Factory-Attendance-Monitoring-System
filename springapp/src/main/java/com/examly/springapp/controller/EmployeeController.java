package com.examly.springapp.controller;

import java.util.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Employee;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private static final Map<Long, Employee> employeeStore = new HashMap<>();
    private static long idCounter = 1;

    // POST /employees
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        employee.setId(idCounter);
        employeeStore.put(idCounter, employee);
        idCounter++;
        return employee;
    }

    // GET /employees/{id}
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeStore.get(id);
    }

    // PUT /employees/{id}
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee employee) {
        employee.setId(id);
        employeeStore.put(id, employee);
        return employee;
    }

    // GET /employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeStore.values());
    }
}
