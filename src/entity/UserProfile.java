
package entity;

public class UserProfile {
    private int profileId;
    private int userId;
    private String avatar;
    private String soLienHe;
    private String diaChi;
    private String noiLamViec;
      
    //  tạo mới hoặc cập nhật từ form
    public UserProfile(int userId, String avatar, String soLienHe, String diaChi, String noiLamViec) {
        this.userId = userId;
        this.avatar = avatar;
        this.soLienHe = soLienHe;
        this.diaChi = diaChi;
        this.noiLamViec = noiLamViec;
    }

    // Dùng khi đọc từ CSDL
    public UserProfile(int profileId, int userId, String avatar, String soLienHe, String diaChi, String noiLamViec) {
        this.profileId = profileId;
        this.userId = userId;
        this.avatar = avatar;
        this.soLienHe = soLienHe;
        this.diaChi = diaChi;
        this.noiLamViec = noiLamViec;
    }
    
    //  khởi tạo (khi chưa có hồ sơ)
    public UserProfile(int userId) {
        this.userId = userId;
    }


    // --- Getters and Setters ---
    public int getProfileId() { return profileId; }
    public void setProfileId(int profileId) { this.profileId = profileId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
    public String getSoLienHe() { return soLienHe; }
    public void setSoLienHe(String soLienHe) { this.soLienHe = soLienHe; }
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    public String getNoiLamViec() { return noiLamViec; }
    public void setNoiLamViec(String noiLamViec) { this.noiLamViec = noiLamViec; }
}