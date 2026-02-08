package com.example.UserFeedbackSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.UserFeedbackSystem.Entity.AdminEntity;
@Repository
public interface AdminRepo extends JpaRepository<AdminEntity, Integer>{

}
