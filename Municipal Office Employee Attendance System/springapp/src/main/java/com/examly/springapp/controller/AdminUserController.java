package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    @GetMapping("/{id}")
    public ResponseEntity<AdminUser> getAdminById(@PathVariable Long id){
        AdminUser admin = adminUserService.getAdminById(id);
        return ResponseEntity.ok(admin);
    }

    @PostMapping("/create")
    public ResponseEntity<AdminUser> createAdmin(@RequestBody AdminUser admin) {
        return ResponseEntity.ok(adminUserService.createAdmin(admin));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminUser> updateAdmin(@PathVariable Long id, @RequestBody AdminUser admin) {
        return ResponseEntity.ok(adminUserService.updateAdmin(id, admin));
    }

    @GetMapping
    public ResponseEntity<List<AdminUser>> getAllAdmins() {
        return ResponseEntity.ok(adminUserService.getAllAdmins());
    }
}
