package com.example.UserFeedbackSystem.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.UserFeedbackSystem.Entity.UserEntity;
import com.example.UserFeedbackSystem.Repo.UserRepo;

import java.util.List;
import java.util.Optional;

@Service

public class UserService {
	@Autowired
    private UserRepo repo;

    public List<UserEntity> getAllUsers() {
        return repo.findAll();
    }

    public Optional<UserEntity> getUserById(int id) {
        return repo.findById(id);
    }

    public UserEntity saveUser(UserEntity user) {
        return repo.save(user);
    }
    
    public UserEntity updateUser(int id, UserEntity userdetails) {
        return repo.findById(id).map(user -> {
            user.setUsername(userdetails.getUsername());
            user.setEmail(userdetails.getEmail());
            user.setPassword(userdetails.getPassword());
            return repo.save(userdetails);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void deleteUser(int id) {
        repo.deleteById(id);
    }
    
    public Page<UserEntity> get_all_data(int page,int size) {
		PageRequest obj = PageRequest.of(page,size);
		return repo.findAll(obj);
		
	}
}
