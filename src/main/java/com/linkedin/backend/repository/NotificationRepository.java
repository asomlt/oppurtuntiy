package com.linkedin.backend.repository;

import com.linkedin.backend.entity.Notification;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
	List<Notification> findByReceiver_Id(Long userId);

}
