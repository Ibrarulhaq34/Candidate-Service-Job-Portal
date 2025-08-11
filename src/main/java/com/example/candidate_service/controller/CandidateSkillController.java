package com.example.candidate_service.controller;

import com.example.candidate_service.model.CandidateSkill;
import com.example.candidate_service.service.CandidateSkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates/{candidateId}/skills")
public class CandidateSkillController {

    @Autowired
    private CandidateSkillService candidateSkillService;

    @PostMapping
    public ResponseEntity<CandidateSkill> addSkill(
            @PathVariable Long candidateId,
            @RequestBody CandidateSkill skill) {
        CandidateSkill savedSkill = candidateSkillService.addSkillToCandidate(candidateId, skill);
        return ResponseEntity.ok(savedSkill);
    }

    @GetMapping
    public ResponseEntity<List<CandidateSkill>> getSkills(@PathVariable Long candidateId) {
        List<CandidateSkill> skills = candidateSkillService.getSkillsByCandidate(candidateId);
        return ResponseEntity.ok(skills);
    }

    @DeleteMapping("/{skillId}")
    public ResponseEntity<?> deleteSkill(@PathVariable Long candidateId, @PathVariable Long skillId) {
        candidateSkillService.deleteSkill(skillId);
        return ResponseEntity.ok("Skill deleted");
    }
}
