
package dao;



import entity.Post;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Lớp DAO cho Post (UC-A02, A04, A05, A06, A07, A08, A09, A10)
 */
public class PostDAO {
    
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

    public Post saveOrUpdate(Post post) {
        String sql;
        boolean isNew = (post.getPostId() == 0);

        if (isNew) {
            sql = "INSERT INTO posts (title, content, authorId, status) VALUES (?, ?, ?, ?)";
        } else {
            sql = "UPDATE posts SET title = ?, content = ?, status = ? WHERE postId = ?";
        }

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, post.getTitle());
            ps.setString(2, post.getContent());
            
            if (isNew) {
                ps.setInt(3, post.getAuthorId());
                ps.setString(4, post.getStatus());
            } else {
                ps.setString(3, post.getStatus());
                ps.setInt(4, post.getPostId());
            }
            
            int rowsAffected = ps.executeUpdate();
            
            if (rowsAffected > 0) {
                if (isNew) {
                    // Lấy postId vừa được tạo
                    try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            post.setPostId(generatedKeys.getInt(1));
                        }
                    }
                }
                return post; // Trả về thực thể đã được cập nhật/thêm mới
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Thất bại
    }

    /**
     * Tìm bài viết theo ID (UC-A04, A07)
     */
    public Post getById(int postId) {
        String sql = "SELECT * FROM posts WHERE postId = ?";
        Post post = null;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, postId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    post = new Post(
                        rs.getInt("postId"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getInt("authorId"),
                        rs.getString("status"),
                        rs.getString("lyDoTuChoi")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return post;
    }
    
    /**
     * (GỘP) Xem danh sách bài viết theo trạng thái (UC-A05, A06, A08)
     */
    public List<Post> findByStatus(int authorId, String status) {
        List<Post> postList = new ArrayList<>();
        String sql = "SELECT * FROM posts WHERE authorId = ? AND status = ? ";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, authorId);
            ps.setString(2, status);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Post post = new Post(
                        rs.getInt("postId"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getInt("authorId"),
                        rs.getString("status"),
                        rs.getString("lyDoTuChoi")
                    );
                    postList.add(post);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return postList;
    }

    /**
     * Cập nhật trạng thái bài viết (UC-A04: Gửi duyệt)
     */
    public boolean updateStatus(int postId, String newStatus) {
        String sql = "UPDATE posts SET status = ? WHERE postId = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, newStatus);
            ps.setInt(2, postId);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

   
    public boolean delete(int postId) {
        String sql = "DELETE FROM posts WHERE postId = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, postId);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // ADMINN
    // Thêm 2 hàm này vào file dao/PostDAO.java

    /**
     * (Admin) Xem danh sách bài viết theo trạng thái (UC-AD01)
     * (Không cần authorId)
     */
    public List<Post> findPostsByStatus(String status) {
        List<Post> postList = new ArrayList<>();
        // Sửa: Bỏ điều kiện authorId
        String sql = "SELECT * FROM posts WHERE status = ?"; 
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, status);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Post post = new Post(
                        rs.getInt("postId"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getInt("authorId"),
                        rs.getString("status"),
                        rs.getString("lyDoTuChoi")
                    );
                    postList.add(post);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return postList;
    }
    
    /**
     * (Admin) Từ chối bài viết (UC-AD03)
     */
    public boolean rejectPost(int postId, String reason) {
        String sql = "UPDATE posts SET status = 'Bị từ chối', lyDoTuChoi = ? WHERE postId = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, reason);
            ps.setInt(2, postId);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}