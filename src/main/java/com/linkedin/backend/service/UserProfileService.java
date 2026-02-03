package com.linkedin.backend.service;

import com.linkedin.backend.dto.ProfileUpdateRequest;
import com.linkedin.backend.dto.UserProfileResponse;

public interface UserProfileService {

    UserProfileResponse getUserProfile(Long userId);

    UserProfileResponse updateProfile(Long userId, ProfileUpdateRequest request);
}
