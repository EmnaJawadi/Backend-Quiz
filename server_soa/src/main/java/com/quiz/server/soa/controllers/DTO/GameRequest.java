package com.quiz.server.soa.controllers.DTO;

public class GameRequest {
    private String name;

    public GameRequest() {}

    public GameRequest(String name) {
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
