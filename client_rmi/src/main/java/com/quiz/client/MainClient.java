package com.quiz.client;

import com.quiz.common.QuizService;
import com.quiz.common.*; // Importe User, Category, Question
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainClient {

    public static void main(String[] args) throws Exception {
        // Connexion au registre RMI sur le port 1099
        Registry r = LocateRegistry.getRegistry("localhost", 1099);

        // Récupération du service distant
        QuizService svc = (QuizService) r.lookup("QuizService");

        Scanner sc = new Scanner(System.in);

        // Inscription / Connexion
        System.out.print("Votre pseudo: ");
        String pseudo = sc.nextLine();
        User u = svc.registerUser(pseudo);
        System.out.println("Bienvenue " + u.getUsername() + " (id=" + u.getId() + ")");

        // Liste des catégories
        List<Category> cats = svc.getCategories();
        for(Category c: cats) {
            System.out.println(c.getId() + " - " + c.getName());
        }

        // Choix de la catégorie
        System.out.print("Choisissez id catégorie: ");
        try {
            int cid = Integer.parseInt(sc.nextLine());

            // Création du jeu
            System.out.print("Nom du jeu: ");
            String gname = sc.nextLine();
            int gid = svc.createGame(gname, cid);

            // Rejoindre le jeu
            svc.joinGame(gid, u.getId());

            System.out.println("Jeu créé id=" + gid + ". Début des questions (tapez exit pour quitter)");

            // --- NOUVEAU : Liste pour stocker les IDs des questions déjà répondues ---
            List<Integer> questionsDejaVues = new ArrayList<>();
            int essaisMax = 0; // Sécurité anti-boucle infinie

            // Boucle de jeu
            while(true){
                // 1. On demande une question au serveur
                Question q = svc.getNextQuestion(gid, u.getId());

                if(q == null){
                    System.out.println("Plus de questions disponibles.");
                    break;
                }

                // 2. FILTRAGE : Si on a déjà vu cette question...
                if (questionsDejaVues.contains(q.getId())) {
                    essaisMax++;
                    // Si on a essayé 20 fois de trouver une nouvelle question sans succès, on arrête
                    // (Cela arrive si vous avez répondu à TOUTES les questions de la catégorie)
                    if(essaisMax > 20) {
                        System.out.println("Vous semblez avoir fait le tour des questions !");
                        break;
                    }
                    // Sinon, on ignore cette question et on recommence la boucle pour en chercher une autre
                    continue;
                }

                // C'est une nouvelle question ! On remet le compteur d'essais à 0
                essaisMax = 0;
                // On l'ajoute à notre liste "vue"
                questionsDejaVues.add(q.getId());

                // 3. Affichage de la question
                System.out.println("------------------------------------------------");
                System.out.println("Q: " + q.getText());
                System.out.println("1) " + q.getOption1());
                System.out.println("2) " + q.getOption2());
                System.out.println("3) " + q.getOption3());
                System.out.println("4) " + q.getOption4());

                System.out.print("Votre réponse (1-4) or 'exit': ");
                String a = sc.nextLine();

                if(a.equalsIgnoreCase("exit")) break;

                try {
                    int chosen = Integer.parseInt(a);
                    boolean ok = svc.submitAnswer(gid, u.getId(), q.getId(), chosen);

                    if (ok) {
                        System.out.println("✅ Bonne réponse!");
                    } else {
                        System.out.println("❌ Mauvaise réponse.");
                    }
                    System.out.println("Score actuel: " + svc.getScore(gid, u.getId()));

                } catch (NumberFormatException e) {
                    System.out.println("⚠️ Veuillez entrer un chiffre entre 1 et 4.");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Erreur : Veuillez entrer un nombre valide pour l'ID catégorie.");
        }

        System.out.println("Merci d'avoir joué !");
    }
}