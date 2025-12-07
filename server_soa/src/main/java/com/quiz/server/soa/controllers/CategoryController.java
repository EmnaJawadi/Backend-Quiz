package com.quiz.server.soa.controllers;

import com.quiz.server.soa.services.SoaService;
import com.quiz.common.Category;
import com.quiz.common.Question;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Indispensable pour que votre JavaScript fonctionne
public class CategoryController {

    private final SoaService svc = new SoaService();

    // URL: http://localhost:8080/api/categories
    @GetMapping("/categories")
    public List<Category> categories(){
        return svc.getCategories();
    }

    @GetMapping("/questions/{categoryId}")
    public List<Question> getQuestions(@PathVariable("categoryId") int categoryId) {
        return svc.getQuestions(categoryId);
    }
}