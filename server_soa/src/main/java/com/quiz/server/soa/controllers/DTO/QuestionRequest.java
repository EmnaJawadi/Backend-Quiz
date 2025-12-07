package com.quiz.server.soa.controllers.DTO;

public class QuestionRequest {
    private int categoryId;

    public QuestionRequest() {}

    public QuestionRequest(int categoryId) {
        this.categoryId = categoryId;
    }

    // Getter et Setter
    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
}
