package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.*;
import com.linkedin.backend.entity.*;
import com.linkedin.backend.repository.*;
import com.linkedin.backend.service.MessagingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessagingServiceImpl implements MessagingService {

    @Autowired
    private ConversationRepository conversationRepository;

    @Autowired
    private ConversationParticipantRepository participantRepository;

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Override
    public Long createConversation(CreateConversationRequest request) {
        Conversation conversation = new Conversation();
        conversationRepository.save(conversation);

        for (Long userId : request.getParticipantIds()) {
            UserProfile user = userProfileRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            ConversationParticipant cp = new ConversationParticipant();
            cp.setConversation(conversation);
            cp.setUserProfile(user);

            participantRepository.save(cp);
        }

        return conversation.getId();
    }

    @Override
    public void sendMessage(Long conversationId, Long senderId, MessageRequest request) {
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        UserProfile sender = userProfileRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Message msg = new Message();
        msg.setConversation(conversation);
        msg.setSender(sender);
        msg.setContent(request.getContent());

        messageRepository.save(msg);
    }

    @Override
    public List<MessageResponse> getMessages(Long conversationId) {
        List<Message> messages =
                messageRepository.findByConversation_Id(conversationId);

        List<MessageResponse> res = new ArrayList<>();
        for (Message m : messages) {
            MessageResponse dto = new MessageResponse();
            dto.setMessageId(m.getId());
            dto.setContent(m.getContent());
            dto.setSenderName(m.getSender().getFullName());
            res.add(dto);
        }
        return res;
    }
}
