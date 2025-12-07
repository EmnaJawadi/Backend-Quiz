package com.quiz.server.soa.controllers.DTO;

public class UserRequest {
    private String name;

    public UserRequest() {}

    public UserRequest(String name) {
        this.name = name;
    }

    // Getter et Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
