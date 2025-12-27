package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private AdminUserService service;

    @PostMapping("/create")
    public AdminUser create(@RequestBody AdminUser admin) {
        return service.create(admin);
    }

    @GetMapping("/{id}")
    public AdminUser get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public AdminUser update(@PathVariable Long id, @RequestBody AdminUser admin) {
        return service.update(id, admin);
    }

    @GetMapping
    public List<AdminUser> getAll() {
        return service.getAll();
    }
}
