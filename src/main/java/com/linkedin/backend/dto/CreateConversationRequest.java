package com.linkedin.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateConversationRequest {
    private List<Long> participantIds; // userProfile IDs
}
