
package entity;

public class Post_Tag {
    private int postTagId;
    private int postId;
    private int tagId;

    // --- Constructors ---
    public Post_Tag(int postId, int tagId) {
        this.postId = postId;
        this.tagId = tagId;
    }
    
    public Post_Tag(int postTagId, int postId, int tagId) {
        this.postTagId = postTagId;
        this.postId = postId;
        this.tagId = tagId;
    }

    // --- Getters and Setters ---
    public int getPostTagId() { return postTagId; }
    public void setPostTagId(int postTagId) { this.postTagId = postTagId; }
    public int getPostId() { return postId; }
    public void setPostId(int postId) { this.postId = postId; }
    public int getTagId() { return tagId; }
    public void setTagId(int tagId) { this.tagId = tagId; }
}