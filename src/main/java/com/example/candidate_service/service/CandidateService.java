package com.example.candidate_service.service;



import com.example.candidate_service.beam.CandidateRequestParm;
import com.example.candidate_service.beam.CandidateView;
import com.example.candidate_service.beam.UserView;
import com.example.candidate_service.model.Candidate;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;
import java.util.Optional;

public interface CandidateService {
    Candidate saveCandidate(Candidate candidate);

    List<Candidate> getAllCandidates();

    Optional<Candidate> getCandidateById(Long id);
    UserView getUserDetailsByCandidateId(Long candidateId);

    CandidateView getByKeycloakUserId(String keycloakUserId);
    CandidateView upsertProfile(String keycloakUserId, CandidateRequestParm request, Jwt jwt);
}