package com.example.UserFeedbackSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.UserFeedbackSystem.Entity.EmailEntity;

public interface EmailRepo extends JpaRepository<EmailEntity, Integer> {

}