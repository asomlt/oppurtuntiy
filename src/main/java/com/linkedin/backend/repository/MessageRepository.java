package com.linkedin.backend.repository;

import com.linkedin.backend.entity.Message;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {

	List<Message> findByConversation_Id(Long conversationId);

}
