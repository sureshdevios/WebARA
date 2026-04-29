package com.example.ARACHATBOT.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ARACHATBOT.Entity.NotificationEntity;

public interface NotificationRepository extends JpaRepository<NotificationEntity, Integer>{

	 NotificationEntity findTopByOrderByIdDesc();
}
