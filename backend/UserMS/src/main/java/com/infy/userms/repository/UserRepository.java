package com.infy.userms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.infy.userms.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
   Optional<User> findByEmail(String email);
   boolean existsByEmail(String email);
   
   @Query("SELECT u FROM User u WHERE " +
          "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
          "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
          "LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
          "LOWER(u.headline) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
          "LOWER(u.jobTitle) LIKE LOWER(CONCAT('%', :keyword, '%'))")
   List<User> searchUsers(@Param("keyword") String keyword);
}