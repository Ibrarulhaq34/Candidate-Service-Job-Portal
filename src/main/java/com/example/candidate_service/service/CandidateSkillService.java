package com.example.candidate_service.service;

import com.example.candidate_service.model.CandidateSkill;
import java.util.List;

public interface CandidateSkillService {
    CandidateSkill addSkillToCandidate(Long candidateId, CandidateSkill skill);
    List<CandidateSkill> getSkillsByCandidate(Long candidateId);
    void deleteSkill(Long skillId);
}
