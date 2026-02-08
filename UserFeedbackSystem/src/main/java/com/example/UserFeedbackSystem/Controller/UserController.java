package com.example.UserFeedbackSystem.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.UserFeedbackSystem.Entity.UserEntity;
import com.example.UserFeedbackSystem.Service.UserService;
@RestController
public class UserController {
	@Autowired
    private UserService userService;

    @GetMapping("/getusers")
    public List<UserEntity> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/getuserbyid/{id}")
    public Optional<UserEntity> getUserById(@PathVariable int id) {
        return userService.getUserById(id);
    }

    @PostMapping("/newuser")
    public UserEntity createUser(@RequestBody UserEntity user) {
        return userService.saveUser(user);
    }
    @PutMapping("/updateUser/{id}")
    public UserEntity updateUser(@PathVariable int id, @RequestBody UserEntity userDetails) {
        return userService.updateUser(id, userDetails);
    }


    @DeleteMapping("/deleteuserbyid/{id}")
    public String deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return "User deleted successfully!";
    }
    @GetMapping("/page")
	public Page<UserEntity> get_all_dt(@RequestParam int page,@RequestParam int size) {
		return userService.get_all_data(page, size);
	}
}
