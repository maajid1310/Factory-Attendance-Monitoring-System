package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    @Autowired
    private AdminUserRepository repo;

    public AdminUser create(AdminUser admin) {
        return repo.save(admin);
    }

    public AdminUser getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public AdminUser update(Long id, AdminUser admin) {
        admin.setId(id);
        return repo.save(admin);
    }

    public List<AdminUser> getAll() {
        return repo.findAll();
    }
}
