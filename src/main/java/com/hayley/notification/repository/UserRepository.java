package com.hayley.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hayley.notification.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
    
}
