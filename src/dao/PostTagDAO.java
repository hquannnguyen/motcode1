package dao;

import entity.Post_Tag;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class PostTagDAO {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/motcode_dt";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Huuquan72456@"; 

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Không tìm thấy MySQL JDBC Driver!");
            e.printStackTrace();
            throw new SQLException("MySQL Driver not found", e);
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
    
    //Xóa tất cả các liên kết thẻ của một bài viết
    public boolean clearTagsForPost(int postId) {
        String sql = "DELETE FROM post_tag WHERE postId = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, postId);
            ps.executeUpdate();
            return true; 
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    //Thêm một liên kết thẻ-bài viết 
    public boolean add(Post_Tag postTag) {
        String sql = "INSERT IGNORE INTO post_tag (postId, tagId) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, postTag.getPostId());
            ps.setInt(2, postTag.getTagId());
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}