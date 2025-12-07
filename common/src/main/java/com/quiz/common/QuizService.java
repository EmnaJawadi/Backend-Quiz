package com.quiz.common;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import com.quiz.common.*;


public interface QuizService extends Remote {
    User registerUser(String username) throws RemoteException;
    List<Category> getCategories() throws RemoteException;
    int createGame(String name, int categoryId) throws RemoteException; // returns gameId
    boolean joinGame(int gameId, int userId) throws RemoteException;
    Question getNextQuestion(int gameId, int userId) throws RemoteException;
    boolean submitAnswer(int gameId, int userId, int questionId, int chosenOption) throws RemoteException;

    boolean submitAnswerProper(int gameId, int userId, int questionId, int chosenOption) throws Exception;

    int getScore(int gameId, int userId) throws RemoteException;
}