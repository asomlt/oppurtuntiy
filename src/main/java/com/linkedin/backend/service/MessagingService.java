package com.linkedin.backend.service;

import com.linkedin.backend.dto.*;

import java.util.List;

public interface MessagingService {

    Long createConversation(CreateConversationRequest request);

    void sendMessage(Long conversationId, Long senderId, MessageRequest request);

    List<MessageResponse> getMessages(Long conversationId);
}
