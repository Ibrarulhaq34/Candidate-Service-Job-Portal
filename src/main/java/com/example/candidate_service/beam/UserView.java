package com.example.candidate_service.beam;



public class UserView {
    private Long id;
    private String name;
    private String email;

    private String phone;


    public UserView() {}

    public UserView(Long id, String name, String email, String password, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;

        this.phone = phone;
    }


    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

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
}
