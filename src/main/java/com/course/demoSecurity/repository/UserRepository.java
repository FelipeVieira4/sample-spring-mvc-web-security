package com.course.demoSecurity.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.course.demoSecurity.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String username);
}
