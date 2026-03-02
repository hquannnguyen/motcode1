
package dao;


import entity.Tag;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Lớp DAO cho Tag (UC-A03)
 */
public class TagDAO {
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
    
    /**
     * Tìm hoặc Tạo mới một Tag (UC-A03)
     * Trả về thực thể Tag (đã có tagId)
     */
    public Tag findOrCreate(String tagName) {
        if (tagName == null || tagName.trim().isEmpty()) {
            return null;
        }
        
        tagName = tagName.trim();
        
        // 1. Thử tìm
        String sqlFind = "SELECT * FROM tags WHERE tagName = ?";
        try (Connection conn = getConnection();
             PreparedStatement psFind = conn.prepareStatement(sqlFind)) {
            
            psFind.setString(1, tagName);
            try (ResultSet rs = psFind.executeQuery()) {
                if (rs.next()) {
                    // Tìm thấy, trả về thực thể
                    return new Tag(rs.getInt("tagId"), rs.getString("tagName"));
                }
            }

            // 2. Không tìm thấy -> Tạo mới
            String sqlCreate = "INSERT INTO tags (tagName) VALUES (?)";
            try (PreparedStatement psCreate = conn.prepareStatement(sqlCreate, Statement.RETURN_GENERATED_KEYS)) {
                
                psCreate.setString(1, tagName);
                psCreate.executeUpdate();
                
                try (ResultSet generatedKeys = psCreate.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int newTagId = generatedKeys.getInt(1);
                        return new Tag(newTagId, tagName); // Trả về thực thể mới
                    }
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Lỗi
    }
    
    /**
     * Lấy tất cả các thẻ của một bài viết
     */
    public List<Tag> findTagsByPostId(int postId) {
        List<Tag> tags = new ArrayList<>();
        // Nối 3 bảng: tags, post_tag, posts
        String sql = "SELECT t.tagId, t.tagName FROM tags t " +
                     "JOIN post_tag pt ON t.tagId = pt.tagId " +
                     "WHERE pt.postId = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, postId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    tags.add(new Tag(rs.getInt("tagId"), rs.getString("tagName")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tags;
    }
}