package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.ProfileUpdateRequest;
import com.linkedin.backend.dto.UserProfileResponse;
import com.linkedin.backend.entity.UserProfile;
import com.linkedin.backend.repository.UserProfileRepository;
import com.linkedin.backend.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Override
    public UserProfileResponse getUserProfile(Long userId) {
        UserProfile user = userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfileResponse res = new UserProfileResponse();
        res.setId(user.getId());
        res.setFullName(user.getFullName());
        res.setHeadline(user.getHeadline());
        res.setAbout(user.getAbout());
        return res;
    }

    @Override
    public UserProfileResponse updateProfile(Long userId, ProfileUpdateRequest request) {
        UserProfile user = userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFullName(request.getFullName());
        user.setHeadline(request.getHeadline());
        user.setAbout(request.getAbout());

        userProfileRepository.save(user);

        UserProfileResponse res = new UserProfileResponse();
        res.setId(user.getId());
        res.setFullName(user.getFullName());
        res.setHeadline(user.getHeadline());
        res.setAbout(user.getAbout());
        return res;
    }
}
