package dao;

import entity.UserProfile;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class UserProfileDAO {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/motcode_dT";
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

    public void ensureProfileExists(int userId) {
        if (findByUserId(userId) == null) {
            String sql = "INSERT INTO user_profiles (userId, avatar, soLienHe, diaChi, noiLamViec) VALUES (?, ?, ?, ?, ?)";
            try (Connection conn = getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                
                ps.setInt(1, userId);
                ps.setString(2, ""); 
                ps.setString(3, ""); 
                ps.setString(4, ""); 
                ps.setString(5, ""); 
                ps.executeUpdate();
                
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    //Tìm hồ sơ theo userId
    public UserProfile findByUserId(int userId) {
        String sql = "SELECT * FROM user_profiles WHERE userId = ?";
        UserProfile profile = null;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    profile = new UserProfile(
                        rs.getInt("profileId"),
                        rs.getInt("userId"),
                        rs.getString("avatar"),
                        rs.getString("soLienHe"),
                        rs.getString("diaChi"),
                        rs.getString("noiLamViec")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return profile;
    }

    /**
     * Cập nhật hồ sơ (UC-A01)
     */
    public boolean saveOrUpdate(UserProfile profile) {
        String sql = "UPDATE user_profiles SET avatar = ?, soLienHe = ?, diaChi = ?, noiLamViec = ? WHERE userId = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, profile.getAvatar());
            ps.setString(2, profile.getSoLienHe());
            ps.setString(3, profile.getDiaChi());
            ps.setString(4, profile.getNoiLamViec());
            ps.setInt(5, profile.getUserId());
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
