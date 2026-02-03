package com.linkedin.backend.repository;

import com.linkedin.backend.entity.ConnectionRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConnectionRequestRepository extends JpaRepository<ConnectionRequest, Long> {

    // All requests sent by a user
    List<ConnectionRequest> findBySender_Id(Long userId);

    // All requests received by a user
    List<ConnectionRequest> findByReceiver_Id(Long userId);

    // Optional helper: check if a request already exists
    boolean existsBySender_IdAndReceiver_Id(Long senderId, Long receiverId);
}
