package com.quiz.server.rmi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SetupDatabase {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:quiz.db";

        System.out.println("🚀 Création et remplissage de la base de données...");

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {


            stmt.execute("PRAGMA foreign_keys = ON;");

            stmt.execute("CREATE TABLE IF NOT EXISTS categories (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL UNIQUE)");

            stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "username TEXT NOT NULL UNIQUE)");

            stmt.execute("CREATE TABLE IF NOT EXISTS games (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "category_id INTEGER NOT NULL, " +
                    "status TEXT NOT NULL DEFAULT 'WAITING', " +
                    "FOREIGN KEY(category_id) REFERENCES categories(id))");

            stmt.execute("CREATE TABLE IF NOT EXISTS questions (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "category_id INTEGER NOT NULL, " +
                    "text TEXT NOT NULL, " +
                    "option1 TEXT, " +
                    "option2 TEXT, " +
                    "option3 TEXT, " +
                    "option4 TEXT, " +
                    "correct_option INTEGER NOT NULL, " +
                    "FOREIGN KEY(category_id) REFERENCES categories(id))");

            stmt.execute("CREATE TABLE IF NOT EXISTS scores (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "user_id INTEGER NOT NULL, " +
                    "game_id INTEGER NOT NULL, " +
                    "score INTEGER DEFAULT 0, " +
                    "FOREIGN KEY(user_id) REFERENCES users(id), " +
                    "FOREIGN KEY(game_id) REFERENCES games(id))");


            System.out.println("📥 Insertion des catégories...");
            stmt.execute("INSERT OR IGNORE INTO categories (id, name) VALUES (1, 'Histoire')");
            stmt.execute("INSERT OR IGNORE INTO categories (id, name) VALUES (2, 'Sciences')");
            stmt.execute("INSERT OR IGNORE INTO categories (id, name) VALUES (3, 'Géographie')");
            stmt.execute("INSERT OR IGNORE INTO categories (id, name) VALUES (4, 'Cinéma')");

            System.out.println("📥 Insertion des questions...");

            addQuestion(stmt, 1, "En quelle année a eu lieu la Révolution française ?", "1789", "1800", "1900", "1945", 1);
            addQuestion(stmt, 1, "Qui était le premier empereur romain ?", "César", "Auguste", "Néron", "Trajan", 2);
            addQuestion(stmt, 1, "En quelle année l'homme a-t-il marché sur la Lune ?", "1960", "1965", "1969", "1975", 3);
            addQuestion(stmt, 1, "Quelle guerre s'est terminée en 1945 ?", "Guerre de 100 ans", "1ère Guerre Mondiale", "Guerre du Vietnam", "2ème Guerre Mondiale", 4);

            addQuestion(stmt, 2, "Quel est le symbole chimique de l'eau ?", "CO2", "H2O", "O2", "NaCl", 2);
            addQuestion(stmt, 2, "Quelle planète est la plus proche du soleil ?", "Vénus", "Terre", "Mars", "Mercure", 4);
            addQuestion(stmt, 2, "Combien de pattes a une araignée ?", "6", "8", "10", "12", 2);
            addQuestion(stmt, 2, "Quel organe pompe le sang dans le corps ?", "Le cerveau", "Les poumons", "Le coeur", "L'estomac", 3);

            addQuestion(stmt, 3, "Quelle est la capitale de l'Espagne ?", "Barcelone", "Madrid", "Séville", "Lisbonne", 2);
            addQuestion(stmt, 3, "Quel est le plus grand océan du monde ?", "Atlantique", "Indien", "Pacifique", "Arctique", 3);
            addQuestion(stmt, 3, "Sur quel continent se trouve l'Égypte ?", "Asie", "Europe", "Afrique", "Amérique", 3);
            addQuestion(stmt, 3, "Quelle ville est surnommée la Grosse Pomme ?", "Londres", "Paris", "New York", "Tokyo", 3);

            // --- QUESTIONS CINÉMA (ID 4) ---
            addQuestion(stmt, 4, "Qui a réalisé le film Titanic ?", "Steven Spielberg", "James Cameron", "George Lucas", "Quentin Tarantino", 2);
            addQuestion(stmt, 4, "Quel est le nom du lion dans Le Roi Lion ?", "Mufasa", "Scar", "Simba", "Nala", 3);
            addQuestion(stmt, 4, "Dans Harry Potter, quelle est la maison de Harry ?", "Serpentard", "Poufsouffle", "Serdaigle", "Gryffondor", 4);

            System.out.println("SUCCÈS : Base de données complète prête à l'emploi !");

        } catch (Exception e) {
            System.out.println(" ERREUR : " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void addQuestion(Statement stmt, int catId, String text, String o1, String o2, String o3, String o4, int correct) {
        try {
            // Attention aux apostrophes dans le texte (remplacer ' par '')
            String safeText = text.replace("'", "''");
            String safeO1 = o1.replace("'", "''");
            String safeO2 = o2.replace("'", "''");
            String safeO3 = o3.replace("'", "''");
            String safeO4 = o4.replace("'", "''");

            String sql = String.format(
                    "INSERT INTO questions (category_id, text, option1, option2, option3, option4, correct_option) " +
                            "VALUES (%d, '%s', '%s', '%s', '%s', '%s', %d)",
                    catId, safeText, safeO1, safeO2, safeO3, safeO4, correct
            );
            stmt.execute(sql);
        } catch (Exception e) {

        }
    }
}