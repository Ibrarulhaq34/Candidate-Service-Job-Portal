package com.example.candidate_service.repository;


import com.example.candidate_service.beam.CandidateView;
import com.example.candidate_service.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    Optional<Candidate> findByKeycloakUserId(String keycloakUserId);
}
