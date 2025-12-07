package com.quiz.server.rmi.model;
public class Score {
    private int id, userId, gameId, score;
    // getters/setters
    public int getId(){return id;} public void setId(int i){id=i;}
    public int getUserId(){return userId;} public void setUserId(int u){userId=u;}
    public int getGameId(){return gameId;} public void setGameId(int g){gameId=g;}
    public int getScore(){return score;} public void setScore(int s){score=s;}
}