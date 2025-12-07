package com.quiz.server.rmi.dao;
import com.quiz.common.*;
import com.quiz.server.rmi.utils.DBHelper;
import java.sql.*;
import java.util.*;
public class QuizDAO {

    public List<Category> getCategories() throws SQLException {
        List<Category> list = new ArrayList<>();
        try (Connection c = DBHelper.getConnection(); PreparedStatement ps =
                c.prepareStatement("SELECT id,name FROM categories")){
            ResultSet rs = ps.executeQuery();
            while(rs.next()) list.add(new Category(rs.getInt(1),
                    rs.getString(2)));
        }
        return list;
    }
    public User createOrGetUser(String username) throws SQLException {
        try (Connection c = DBHelper.getConnection()){
            PreparedStatement ps = c.prepareStatement("SELECT id,username FROM users WHERE username=?");
                    ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) return new User(rs.getInt(1), rs.getString(2));
            ps = c.prepareStatement("INSERT INTO users(username) VALUES(?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, username); ps.executeUpdate();
            ResultSet gk = ps.getGeneratedKeys(); gk.next();
            return new User(gk.getInt(1), username);
        }
    }
    public int createGame(String name, int categoryId) throws SQLException {
        try(Connection c = DBHelper.getConnection(); PreparedStatement ps =
                c.prepareStatement("INSERT INTO games(name,category_id) VALUES(?,?)",
                        Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, name); ps.setInt(2, categoryId); ps.executeUpdate();
            ResultSet gk = ps.getGeneratedKeys(); gk.next(); return
                    gk.getInt(1);
        }
    }
    public Question getRandomQuestionForCategory(int categoryId) throws
            SQLException {
        try(Connection c = DBHelper.getConnection(); PreparedStatement ps =
                c.prepareStatement("SELECT id, text, option1, option2, option3, option4, correct_option FROM questions WHERE category_id = ? ORDER BY RANDOM() LIMIT 1"))
        {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Question q = new Question();
                q.setId(rs.getInt(1)); q.setText(rs.getString(2));
                q.setOption1(rs.getString(3)); q.setOption2(rs.getString(4));
                q.setOption3(rs.getString(5)); q.setOption4(rs.getString(6));
                q.setCorrectOption(rs.getInt(7)); q.setCategoryId(categoryId);
                return q;
            }
            return null;
        }
    }
    public void addOrUpdateScore(int userId, int gameId, int delta) throws
            SQLException {
        try(Connection c = DBHelper.getConnection()){
            PreparedStatement ps = c.prepareStatement("SELECT id,score FROM scores WHERE user_id=? AND game_id=?");
                    ps.setInt(1,userId); ps.setInt(2,gameId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                int id = rs.getInt(1); int cur = rs.getInt(2);
                PreparedStatement up = c.prepareStatement("UPDATE scores SET score=? WHERE id=?"); up.setInt(1, cur+delta); up.setInt(2, id);
                        up.executeUpdate();
            } else {
                PreparedStatement ins = c.prepareStatement("INSERT INTO scores(user_id,game_id,score) VALUES(?,?,?)"); ins.setInt(1,userId);
                ins.setInt(2,gameId); ins.setInt(3,delta); ins.executeUpdate();
            }
        }
    }
    public int getScore(int userId, int gameId) throws SQLException {
        try(Connection c = DBHelper.getConnection(); PreparedStatement ps =
                c.prepareStatement("SELECT score FROM scores WHERE user_id=? AND game_id=?")) {
            ps.setInt(1, userId);
            ps.setInt(2, gameId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return
                    rs.getInt(1);
            else return 0;
        }}
// ... laissez les autres méthodes (getCategories, etc.) ...

    // AJOUTER CETTE MÉTHODE :
    public List<Question> getAllQuestionsByCategoryId(int categoryId) throws SQLException {
        List<Question> list = new ArrayList<>();
        // Attention : on sélectionne tout (*) sauf si vous voulez filtrer
        String sql = "SELECT id, text, option1, option2, option3, option4, correct_option, category_id FROM questions WHERE category_id = ?";

        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)){

            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Question q = new Question();
                q.setId(rs.getInt("id"));
                q.setText(rs.getString("text"));
                q.setOption1(rs.getString("option1"));
                q.setOption2(rs.getString("option2"));
                q.setOption3(rs.getString("option3"));
                q.setOption4(rs.getString("option4"));
                q.setCorrectOption(rs.getInt("correct_option"));
                q.setCategoryId(rs.getInt("category_id"));
                list.add(q);
            }
        }
        return list;
    }}