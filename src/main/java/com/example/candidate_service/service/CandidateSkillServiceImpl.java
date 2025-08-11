package com.example.candidate_service.service;

import com.example.candidate_service.model.Candidate;
import com.example.candidate_service.model.CandidateSkill;
import com.example.candidate_service.repository.CandidateRepository;
import com.example.candidate_service.repository.CandidateSkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateSkillServiceImpl implements CandidateSkillService {

    @Autowired
    private CandidateSkillRepository candidateSkillRepository;

    @Autowired
    private CandidateRepository candidateRepository;

    @Override
    public CandidateSkill addSkillToCandidate(Long candidateId, CandidateSkill skill) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
        skill.setCandidate(candidate);
        return candidateSkillRepository.save(skill);
    }

    @Override
    public List<CandidateSkill> getSkillsByCandidate(Long candidateId) {
        return candidateSkillRepository.findByCandidateId(candidateId);
    }

    @Override
    public void deleteSkill(Long skillId) {
        candidateSkillRepository.deleteById(skillId);
    }
}
