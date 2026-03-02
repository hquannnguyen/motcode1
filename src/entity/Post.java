
package entity;

public class Post {
    private int postId;
    private String title;
    private String content;
    private int authorId;
    private String status;
    private String lyDoTuChoi;
    // Có thể thêm createdAt, updatedAt nếu cần

    // --- Constructors ---
    
    // Constructor rỗng (dùng khi tạo bài mới)
    public Post() {}

    // Dùng khi  Lưu nháp - UC-A02
    public Post(String title, String content, int authorId, String status) {
        this.title = title;
        this.content = content;
        this.authorId = authorId;
        this.status = status; // Thường là "Nháp"
    }

    // Dùng khi cập nhật (UC-A09)
    public Post(int postId, String title, String content, int authorId, String status) {
        this.postId = postId;
        this.title = title;
        this.content = content;
        this.authorId = authorId;
        this.status = status;
    }

    // Dùng khi đọc từ CSDL
    public Post(int postId, String title, String content, int authorId, String status, String lyDoTuChoi) {
        this.postId = postId;
        this.title = title;
        this.content = content;
        this.authorId = authorId;
        this.status = status;
        this.lyDoTuChoi = lyDoTuChoi;
    }

    // --- Getters and Setters ---
    public int getPostId() { return postId; }
    public void setPostId(int postId) { this.postId = postId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getLyDoTuChoi() { return lyDoTuChoi; }
    public void setLyDoTuChoi(String lyDoTuChoi) { this.lyDoTuChoi = lyDoTuChoi; }

    // Ghi đè toString để hiển thị trên JTable/JList
    @Override
    public String toString() {
        // Cung cấp thông tin ngắn gọn nhưng hữu ích cho JList
        if (title == null || title.isEmpty()) {
            return "(Bài viết mới)";
        }
        return title + " [" + status + "]";
    }
}