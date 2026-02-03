package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.ConnectionRequestResponse;
import com.linkedin.backend.entity.ConnectionRequest;
import com.linkedin.backend.entity.Follower;
import com.linkedin.backend.entity.UserProfile;
import com.linkedin.backend.repository.ConnectionRequestRepository;
import com.linkedin.backend.repository.FollowerRepository;
import com.linkedin.backend.repository.UserProfileRepository;
import com.linkedin.backend.service.ConnectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ConnectionServiceImpl implements ConnectionService {

    @Autowired
    private ConnectionRequestRepository connectionRequestRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private FollowerRepository followerRepository;

    @Override
    public void sendRequest(Long senderId, Long receiverId) {
        UserProfile sender = userProfileRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        UserProfile receiver = userProfileRepository.findById(receiverId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        ConnectionRequest req = new ConnectionRequest();
        req.setSender(sender);
        req.setReceiver(receiver);
        req.setStatus("PENDING");

        connectionRequestRepository.save(req);
    }

    @Override
    public void acceptRequest(Long requestId) {
        ConnectionRequest req = connectionRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        req.setStatus("ACCEPTED");
        connectionRequestRepository.save(req);

        // Auto-follow each other
        followUser(req.getSender().getId(), req.getReceiver().getId());
        followUser(req.getReceiver().getId(), req.getSender().getId());
    }

    @Override
    public void rejectRequest(Long requestId) {
        ConnectionRequest req = connectionRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        req.setStatus("REJECTED");
        connectionRequestRepository.save(req);
    }

    @Override
    public List<ConnectionRequestResponse> getReceivedRequests(Long userId) {
        List<ConnectionRequest> list =
                connectionRequestRepository.findByReceiver_Id(userId);

        List<ConnectionRequestResponse> res = new ArrayList<>();
        for (ConnectionRequest r : list) {
            ConnectionRequestResponse dto = new ConnectionRequestResponse();
            dto.setRequestId(r.getId());
            dto.setSenderId(r.getSender().getId());
            dto.setSenderName(r.getSender().getFullName());
            dto.setStatus(r.getStatus());
            res.add(dto);
        }
        return res;
    }

    @Override
    public void followUser(Long followerId, Long followingId) {
        UserProfile follower = userProfileRepository.findById(followerId)
                .orElseThrow(() -> new RuntimeException("Follower not found"));

        UserProfile following = userProfileRepository.findById(followingId)
                .orElseThrow(() -> new RuntimeException("Following not found"));

        Follower f = new Follower();
        f.setFollower(follower);
        f.setFollowing(following);

        followerRepository.save(f);
    }
}
