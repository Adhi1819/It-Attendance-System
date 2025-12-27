package com.examly.springapp.controller;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    // ✅ POST /admin/create
    @PostMapping("/create")
    public AdminUser addAdmin(@RequestBody AdminUser admin) {
        return adminUserService.addAdmin(admin);
    }

    // ✅ GET /admin/{id}
    @GetMapping("/{id}")
    public AdminUser getAdminById(@PathVariable Long id) {
        return adminUserService.getAdminById(id);
    }

    // ✅ PUT /admin/{id}
    @PutMapping("/{id}")
    public AdminUser updateAdmin(@PathVariable Long id, @RequestBody AdminUser admin) {
        return adminUserService.updateAdmin(id, admin);
    }

    // ✅ GET /admin
    @GetMapping
    public List<AdminUser> getAllAdmins() {
        return adminUserService.getAllAdmins();
    }
}
