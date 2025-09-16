package com.example.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.test.entity.AppUser;

public interface UserRepository extends JpaRepository<AppUser, Long> {
}