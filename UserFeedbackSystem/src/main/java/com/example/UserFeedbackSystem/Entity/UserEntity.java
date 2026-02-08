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
@Table(name="user")
@Getter
@Setter
public class UserEntity {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="id")
	 private Long id;
	 @Column(name="username")
	 private String username;
	 @Column(name="email")
	 private String email;
	 @Column(name="password")
	 private String password;
}
