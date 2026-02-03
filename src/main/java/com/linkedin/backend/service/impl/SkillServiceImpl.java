package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.SkillResponse;
import com.linkedin.backend.entity.Skill;
import com.linkedin.backend.entity.UserProfile;
import com.linkedin.backend.entity.UserSkill;
import com.linkedin.backend.repository.SkillRepository;
import com.linkedin.backend.repository.UserProfileRepository;
import com.linkedin.backend.repository.UserSkillRepository;
import com.linkedin.backend.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillServiceImpl implements SkillService {

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private UserSkillRepository userSkillRepository;

    // 1️⃣ Create new skill (Java, SQL, Spring Boot)
    @Override
    public SkillResponse createNewSkill(String name) {
        Skill skill = new Skill();
        skill.setName(name);

        skillRepository.save(skill);

        return mapToResponse(skill);
    }

    // 2️⃣ Add skill to user
    @Override
    public SkillResponse addSkillToUser(Long userId, Long skillId) {

        UserProfile user = userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        UserSkill userSkill = new UserSkill();
        userSkill.setUserProfile(user);
        userSkill.setSkill(skill);

        userSkillRepository.save(userSkill);

        return mapToResponse(skill);
    }

    // 3️⃣ Remove skill from user
    @Override
    public void removeSkillFromUser(Long userId, Long skillId) {

        List<UserSkill> userSkills =
                userSkillRepository.findByUserProfile_Id(userId);

        for (UserSkill us : userSkills) {
            if (us.getSkill().getId().equals(skillId)) {
                userSkillRepository.delete(us);
                return;
            }
        }

        throw new RuntimeException("Skill not found for this user");
    }

    // 4️⃣ Get all skills of a user
    @Override
    public List<SkillResponse> getUserSkills(Long userId) {

        List<UserSkill> userSkills =
                userSkillRepository.findByUserProfile_Id(userId);

        List<SkillResponse> responses = new ArrayList<>();

        for (UserSkill us : userSkills) {
            responses.add(mapToResponse(us.getSkill()));
        }

        return responses;
    }

    // 🔁 Mapper method
    private SkillResponse mapToResponse(Skill skill) {
        SkillResponse response = new SkillResponse();
        response.setId(skill.getId());
        response.setName(skill.getName());
        return response;
    }
}
