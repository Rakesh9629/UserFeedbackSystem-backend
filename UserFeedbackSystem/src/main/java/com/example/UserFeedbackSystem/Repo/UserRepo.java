package com.example.UserFeedbackSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.UserFeedbackSystem.Entity.UserEntity;
@Repository
public interface UserRepo extends JpaRepository<UserEntity, Integer>{

}
