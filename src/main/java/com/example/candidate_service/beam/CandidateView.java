package com.example.candidate_service.beam;

import com.example.candidate_service.model.Candidate;

public class CandidateView {
    private Long id;
    private String name;
    private String email;
    private Long userId;

    private String phone;



//    public CandidateView(Long id, String name, String email, Long userId) {
//        this.id = id;
//        this.name = name;
//        this.email = email;
//        this.userId = userId;
//
//    }


    public CandidateView(Candidate candidate) {
        this.id = candidate.getId();
        this.name = candidate.getName();
        this.email = candidate.getEmail();
        this.phone = candidate.getPhone();
        this.userId = candidate.getUserId();

    }

    public CandidateView(Long id, String name, String email, Long userId) {
    }

    public CandidateView(Long id, String name, String email, Long userId, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.userId = userId;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getPhone() {
        return phone;
    }



    public void setPhone(String phone) {
        this.phone = phone;
    }

}
