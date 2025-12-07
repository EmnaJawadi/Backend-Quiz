package com.quiz.server.soa.controllers.DTO;

public class ScoreRequest {
    private int userId;
    private int gameId;
    private int categoryId;
    private int score;

    public ScoreRequest() {}

    public ScoreRequest(int userId, int gameId, int categoryId, int score) {
        this.userId = userId;
        this.gameId = gameId;
        this.categoryId = categoryId;
        this.score = score;
    }

    // Getters et Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getGameId() {
        return gameId;
    }

    public void setGameId(int gameId) {
        this.gameId = gameId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
