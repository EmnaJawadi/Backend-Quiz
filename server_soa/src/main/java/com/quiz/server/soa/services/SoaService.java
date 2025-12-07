package com.quiz.server.soa.services;

import com.quiz.common.Category;
import com.quiz.common.Question;
import com.quiz.server.rmi.dao.QuizDAO;
import java.util.List;
import java.util.Collections;

public class SoaService {

    // Le service utilise le DAO pour parler à la base de données
    private QuizDAO dao = new QuizDAO();

    // Récupérer les catégories
    public List<Category> getCategories(){
        try {
            return dao.getCategories();
        } catch(Exception e){
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    // Récupérer les questions par catégorie
    // IMPORTANT : Assurez-vous d'avoir ajouté getAllQuestionsByCategoryId dans QuizDAO (voir étapes précédentes)
    public List<Question> getQuestions(int categoryId){
        try {
            return dao.getAllQuestionsByCategoryId(categoryId);
        } catch(Exception e){
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}