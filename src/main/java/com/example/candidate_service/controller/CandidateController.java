package com.example.candidate_service.controller;


import com.example.candidate_service.beam.CandidateRequestParm;
import com.example.candidate_service.beam.CandidateView;
import com.example.candidate_service.beam.UserView;
import com.example.candidate_service.model.Candidate;
import com.example.candidate_service.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<?> createCandidate(@PathVariable Long userId, @RequestBody Candidate candidate) {
        try {
            candidate.setUserId(userId);
            Candidate saved = candidateService.saveCandidate(candidate);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }


    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        List<Candidate> candidates = candidateService.getAllCandidates();
        return ResponseEntity.ok(candidates);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getUser(@PathVariable Long id) {
        return candidateService.getCandidateById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/user")
    public UserView getUserDetails(@PathVariable("id") Long candidateId) {
        return candidateService.getUserDetailsByCandidateId(candidateId);
    }

    @GetMapping("/me")
    public ResponseEntity<CandidateView> getMyProfile(@AuthenticationPrincipal Jwt jwt) {
        String keycloakUserId = jwt.getSubject();
        CandidateView candidateView = candidateService.getByKeycloakUserId(keycloakUserId);
        if (candidateView == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(candidateView);
    }

    // POST /api/candidates/me
    @PostMapping("/me")
    public ResponseEntity<CandidateView> upsertMyProfile(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody CandidateRequestParm request
    ) {
        String keycloakUserId = jwt.getSubject();
        CandidateView candidateView = candidateService.upsertProfile(keycloakUserId, request, jwt);
        return ResponseEntity.ok(candidateView);
    }

    private CandidateView toView(Candidate candidate) {
        return new CandidateView(
                candidate.getId(),
                candidate.getName(),
                candidate.getEmail(),
                candidate.getUserId()
        );
    }


}
