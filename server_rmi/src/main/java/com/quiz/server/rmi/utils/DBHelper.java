package com.quiz.server.rmi.utils;

import java.sql.*;

public class DBHelper {
    // Connexion vers un fichier "quiz.db" à la racine du projet
    private static final String URL = "jdbc:sqlite:quiz.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}