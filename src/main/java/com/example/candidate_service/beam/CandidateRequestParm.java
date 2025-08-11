package com.example.candidate_service.beam;

public class CandidateRequestParm {

    private String name;
    private String email;

    private String phone;



    public CandidateRequestParm() {}

    public CandidateRequestParm(String name, String email, String password, String phone, Long roleId) {
        this.name = name;
        this.email = email;

        this.phone = phone;

    }

    // Getters and Setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }



    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
}
