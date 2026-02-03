package com.linkedin.backend.controller;

import com.linkedin.backend.dto.ConnectionRequestResponse;
import com.linkedin.backend.service.ConnectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/connections")
public class ConnectionController {

    @Autowired
    private ConnectionService connectionService;

    @PostMapping("/request")
    public String sendRequest(
            @RequestParam Long senderId,
            @RequestParam Long receiverId) {

        connectionService.sendRequest(senderId, receiverId);
        return "Connection request sent";
    }

    @PostMapping("/accept/{requestId}")
    public String accept(@PathVariable Long requestId) {
        connectionService.acceptRequest(requestId);
        return "Connection accepted";
    }

    @PostMapping("/reject/{requestId}")
    public String reject(@PathVariable Long requestId) {
        connectionService.rejectRequest(requestId);
        return "Connection rejected";
    }

    @GetMapping("/received/{userId}")
    public List<ConnectionRequestResponse> received(@PathVariable Long userId) {
        return connectionService.getReceivedRequests(userId);
    }
}
