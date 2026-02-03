package com.linkedin.backend.controller;

import com.linkedin.backend.dto.SkillRequest;
import com.linkedin.backend.dto.SkillResponse;
import com.linkedin.backend.service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    @Autowired
    private SkillService skillService;

    // 1️⃣ Create a new skill (Java, SQL, Spring Boot)
    @PostMapping("/new")
    public SkillResponse createSkill(@RequestBody SkillRequest request) {
        return skillService.createNewSkill(request.getName());
    }

    // 2️⃣ Add skill to user
    @PostMapping("/{userId}/add/{skillId}")
    public SkillResponse addSkillToUser(
            @PathVariable Long userId,
            @PathVariable Long skillId) {

        return skillService.addSkillToUser(userId, skillId);
    }

    // 3️⃣ Get skills of a user
    @GetMapping("/{userId}")
    public List<SkillResponse> getUserSkills(@PathVariable Long userId) {
        return skillService.getUserSkills(userId);
    }

    // 4️⃣ Remove skill from user
    @DeleteMapping("/{userId}/remove/{skillId}")
    public String removeSkill(
            @PathVariable Long userId,
            @PathVariable Long skillId) {

        skillService.removeSkillFromUser(userId, skillId);
        return "Skill removed successfully";
    }
}
