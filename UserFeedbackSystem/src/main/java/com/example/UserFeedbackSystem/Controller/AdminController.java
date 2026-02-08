package com.example.UserFeedbackSystem.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.UserFeedbackSystem.Entity.AdminEntity;
import com.example.UserFeedbackSystem.Service.AdminService;
@RestController
public class AdminController {
	@Autowired
    private AdminService adminService;

    @GetMapping("/getalladmins")
    public List<AdminEntity> getAllAdmins() {
        return adminService.getAllAdmins();
    }

    @GetMapping("/getadminbyid/{id}")
    public Optional<AdminEntity> getAdminById(@PathVariable int id) {
        return adminService.getAdminById(id);
    }

    @PostMapping("/newadmin")
    public AdminEntity createAdmin(@RequestBody AdminEntity admin) {
        return adminService.saveAdmin(admin);
    }

    @PutMapping("/updateAdmin/{id}")
    public AdminEntity updateAdmin(@PathVariable int id, @RequestBody AdminEntity adminDetails) {
        return adminService.updateAdmin(id, adminDetails);
    }

    @DeleteMapping("/deleteadmin/{id}")
    public String deleteAdmin(@PathVariable int id) {
        adminService.deleteAdmin(id);
        return "Admin deleted successfully!";
    }
}
