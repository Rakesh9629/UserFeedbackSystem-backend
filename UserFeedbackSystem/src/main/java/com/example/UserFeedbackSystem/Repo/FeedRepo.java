package com.example.UserFeedbackSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.UserFeedbackSystem.Entity.FeedEntity;

public interface FeedRepo extends JpaRepository<FeedEntity, Integer>{

}
