package com.hayley.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hayley.notification.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    
}