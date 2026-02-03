package com.linkedin.backend.controller;

import com.linkedin.backend.dto.*;
import com.linkedin.backend.service.MessagingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessagingController {

    @Autowired
    private MessagingService messagingService;

    @PostMapping("/conversation")
    public Long createConversation(
            @RequestBody CreateConversationRequest request) {
        return messagingService.createConversation(request);
    }

    @PostMapping("/{conversationId}/send/{senderId}")
    public String sendMessage(
            @PathVariable Long conversationId,
            @PathVariable Long senderId,
            @RequestBody MessageRequest request) {

        messagingService.sendMessage(conversationId, senderId, request);
        return "Message sent";
    }

    @GetMapping("/{conversationId}")
    public List<MessageResponse> getMessages(
            @PathVariable Long conversationId) {

        return messagingService.getMessages(conversationId);
    }
}
