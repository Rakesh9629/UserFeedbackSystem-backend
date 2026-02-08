package com.example.UserFeedbackSystem.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "feedback")
@Getter
@Setter
public class FeedEntity {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id", updatable = false, nullable = false)
	    private Long id;

	    @Column(name = "username", nullable = false, length = 50, unique = true)
	    private String username;

	    @Column(name = "comment", columnDefinition = "TEXT")
	    private String comment;

	    @Column(name = "rating", nullable = false)
	    private int rating;
}
