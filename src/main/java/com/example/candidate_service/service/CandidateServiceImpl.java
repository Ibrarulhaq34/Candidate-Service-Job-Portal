package com.example.candidate_service.service;


import com.example.candidate_service.beam.CandidateRequestParm;
import com.example.candidate_service.beam.CandidateView;
import com.example.candidate_service.beam.UserView;
import com.example.candidate_service.common.CommonService;
import com.example.candidate_service.model.Candidate;
import com.example.candidate_service.repository.CandidateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {
    @Autowired
    private CandidateRepository candidateRepository;
    @Autowired
    private CommonService commonService;

    @Override
    public Candidate saveCandidate(Candidate candidate) {
        //commonService.helloWorld();
        return candidateRepository.save(candidate);
    }
    @Override
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    @Override
    public UserView getUserDetailsByCandidateId(Long candidateId) {

        Long userId = candidateId;
        return commonService.fetchUserById(userId);
    }

    @Override
    public Optional<Candidate> getCandidateById(Long id) {
        return candidateRepository.findById(id);
    }

    @Override
    public CandidateView upsertProfile(String keycloakUserId, CandidateRequestParm request, Jwt jwt) {
        Candidate candidate = candidateRepository.findByKeycloakUserId(keycloakUserId)
                .orElse(new Candidate());

        candidate.setKeycloakUserId(keycloakUserId);
        candidate.setName(request.getName() != null ? request.getName() : jwt.getClaimAsString("name"));
        candidate.setEmail(request.getEmail() != null ? request.getEmail() : jwt.getClaimAsString("email"));
        candidate.setPhone(request.getPhone());

        candidateRepository.save(candidate);
        return new CandidateView(candidate);
    }

    @Override
    public CandidateView getByKeycloakUserId(String keycloakUserId) {
        return candidateRepository.findByKeycloakUserId(keycloakUserId)
                .map(CandidateView::new)
                .orElse(null);
    }
}
