package com.infy.userms.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @Column(nullable = false, length = 50)
   private String firstName;

   @Column(nullable = false, length = 50)
   private String lastName;

   @Column(nullable = false, unique = true, length = 100)
   private String email;

   @Column(nullable = false)
   private String password;

   private String headline;
   private String jobTitle;
   private String location;
   private String summary;
   private String profilePhotoUrl;
   private String education;

   @Column(nullable = false)
   private Boolean profileSetupComplete = false;

   private Integer failedLoginAttempts = 0;
   private LocalDateTime lastFailedLoginAttempt;
   private LocalDateTime accountLockedUntil;

   @Column(nullable = false)
   private LocalDateTime createdAt = LocalDateTime.now();

   private LocalDateTime updatedAt = LocalDateTime.now();
}
 