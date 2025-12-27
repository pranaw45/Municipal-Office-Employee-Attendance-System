package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;
import java.util.List;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    @Autowired
    private AdminUserRepository repository;

    @Override
    public AdminUser createAdmin(AdminUser admin) {
        return repository.save(admin);
    }

    @Override
    public AdminUser getAdminById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public AdminUser updateAdmin(Long id, AdminUser admin) {
        admin.setId(id);
        return repository.save(admin);
    }

    @Override
    public List<AdminUser> getAllAdmins() {
        return repository.findAll();
    }
}