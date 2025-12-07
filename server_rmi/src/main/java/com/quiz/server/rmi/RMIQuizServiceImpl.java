package com.quiz.server.rmi;

import com.quiz.common.Category;
import com.quiz.common.QuizService;
import com.quiz.common.User;
import com.quiz.common.*; // Important pour Category, User, Question
import com.quiz.server.rmi.dao.QuizDAO;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.*;

public class RMIQuizServiceImpl extends UnicastRemoteObject implements QuizService {

    private QuizDAO dao = new QuizDAO();
    private Map<Integer,Integer> gameCategory = new HashMap<>(); // gameId -> categoryId

    protected RMIQuizServiceImpl() throws RemoteException { super(); }

    @Override
    public User registerUser(String username) throws RemoteException {
        try { return dao.createOrGetUser(username); } catch(Exception e){ throw
                new RemoteException(e.getMessage()); }
    }

    @Override
    public List<Category> getCategories() throws RemoteException {
        try { return dao.getCategories(); } catch(Exception e){ throw new
                RemoteException(e.getMessage()); }
    }

    @Override
    public int createGame(String name, int categoryId) throws RemoteException {
        try {
            int gid = dao.createGame(name, categoryId);
            gameCategory.put(gid, categoryId);
            return gid;
        } catch(Exception e){
            throw new RemoteException(e.getMessage());
        }
    }

    @Override
    public boolean joinGame(int gameId, int userId) throws RemoteException {
        try {
            dao.addOrUpdateScore(userId, gameId, 0);
            return true;
        } catch(Exception e){
            throw new RemoteException(e.getMessage());
        }
    }

    @Override
    public Question getNextQuestion(int gameId, int userId) throws RemoteException {
        try {
            int cat = gameCategory.getOrDefault(gameId, 0);
            // Note: ici on prend une question au hasard, mais idéalement il faudrait filtrer celles déjà répondues
            return dao.getRandomQuestionForCategory(cat);
        } catch(Exception e){
            throw new RemoteException(e.getMessage());
        }
    }

    @Override
    public boolean submitAnswer(int gameId, int userId, int questionId, int chosenOption) throws RemoteException {
        try {
            // C'est ici qu'on appelle la méthode corrigée
            return submitAnswerProper(gameId, userId, questionId, chosenOption);
        } catch(Exception e){
            throw new RemoteException(e.getMessage());
        }
    }

    // Pas de @Override ici, c'est une méthode privée interne
    public boolean submitAnswerProper(int gameId, int userId, int questionId, int chosenOption) throws Exception {
        int correct = -1;

        // ÉTAPE 1 : LECTURE (On récupère la bonne réponse)
        // On ouvre la connexion, on lit, et ON LA FERME tout de suite
        try (java.sql.Connection c = com.quiz.server.rmi.utils.DBHelper.getConnection();
             java.sql.PreparedStatement ps = c.prepareStatement("SELECT correct_option FROM questions WHERE id=?")){

            ps.setInt(1, questionId);
            java.sql.ResultSet rs = ps.executeQuery();

            if(rs.next()){
                correct = rs.getInt(1);
            }
        } // <--- Connexion fermée ici, le fichier SQLite est libéré

        // ÉTAPE 2 : ÉCRITURE (Mise à jour du score)
        // On écrit seulement maintenant que la lecture est finie
        if(correct != -1 && correct == chosenOption){
            dao.addOrUpdateScore(userId, gameId, 1);
            return true;
        }

        return false;
    }

    @Override
    public int getScore(int gameId, int userId) throws RemoteException {
        try { return dao.getScore(userId, gameId); } catch(Exception e){ throw
                new RemoteException(e.getMessage()); }
    }
}