package com.linkedin.backend.service;

import java.util.List;

import com.linkedin.backend.dto.SkillResponse;

public interface SkillService {
    SkillResponse createNewSkill(String name);
    SkillResponse addSkillToUser(Long userId, Long skillId);
    void removeSkillFromUser(Long userId, Long skillId);
    List<SkillResponse> getUserSkills(Long userId);
}
