package com.linkedin.backend.service;

import com.linkedin.backend.dto.ConnectionRequestResponse;
import java.util.List;

public interface ConnectionService {

    void sendRequest(Long senderId, Long receiverId);

    void acceptRequest(Long requestId);

    void rejectRequest(Long requestId);

    List<ConnectionRequestResponse> getReceivedRequests(Long userId);

    void followUser(Long followerId, Long followingId);
}
