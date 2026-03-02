package view;

import dao.UserProfileDAO;
import entity.User;
import entity.UserProfile;
import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class frmCapNhatHoSo extends javax.swing.JDialog {

    private User currentUser; 
    private UserProfileDAO profileDAO; 
    private UserProfile currentProfile; 

    public frmCapNhatHoSo(java.awt.Frame parent, boolean modal, User user) {
        super(parent, modal);
        initComponents();
        
        this.currentUser = user;
        this.profileDAO = new UserProfileDAO();
        
        setTitle("Cập nhật hồ sơ cho: " + currentUser.getUsername());
        setLocationRelativeTo(parent);
        
        loadProfile();
    }

   
    private void loadProfile() {
        // 1. (Controller) Gọi DAO
        this.currentProfile = profileDAO.findByUserId(currentUser.getUserId());
        
        if (this.currentProfile != null) {
            // Đẩy dữ liệu (Thực thể) lên View
           
            txtSoLienHe.setText(currentProfile.getSoLienHe());
            txtDiaChi.setText(currentProfile.getDiaChi());
            txtNoiLamViec.setText(currentProfile.getNoiLamViec());
            
            // Hiển thị ảnh
            displayImage(currentProfile.getAvatar());
        }
    }
    
    
     // Controller (Helper): Hiển thị ảnh lên JLabel    
    private void displayImage(String imagePath) {
        if (imagePath == null || imagePath.isEmpty()) {
            lblAvatarImage.setIcon(null); // Xóa ảnh
            lblAvatarImage.setText("[Chưa có ảnh]");
            return;
        }
        
        try {
            File imgFile = new File(imagePath);
            if (!imgFile.exists()) {
                lblAvatarImage.setIcon(null);
                lblAvatarImage.setText("[Lỗi: Không tìm thấy ảnh]");
                return;
            }

            // Tạo ImageIcon
            ImageIcon icon = new ImageIcon(imagePath);
            
            // Lấy kích thước của JLabel
            int labelWidth = lblAvatarImage.getWidth();
            int labelHeight = lblAvatarImage.getHeight();
            
            // Nếu label chưa có kích thước, gán tạm (ví dụ 120x120)
            if (labelWidth == 0) labelWidth = 120;
            if (labelHeight == 0) labelHeight = 120;

            // Thay đổi kích thước ảnh để vừa với JLabel
            Image image = icon.getImage().getScaledInstance(labelWidth, labelHeight, Image.SCALE_SMOOTH);
            
            // Đặt ảnh đã thay đổi kích thước
            lblAvatarImage.setIcon(new ImageIcon(image));
            lblAvatarImage.setText(""); // Xóa text
        } catch (Exception e) {
            e.printStackTrace();
            lblAvatarImage.setIcon(null);
            lblAvatarImage.setText("[Lỗi tải ảnh]");
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblAvatar = new javax.swing.JLabel();
        lblSoLienHe = new javax.swing.JLabel();
        txtSoLienHe = new javax.swing.JTextField();
        lblDiaChi = new javax.swing.JLabel();
        txtDiaChi = new javax.swing.JTextField();
        lblNoiLamViec = new javax.swing.JLabel();
        txtNoiLamViec = new javax.swing.JTextField();
        btnSave = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jPanelAvatar = new javax.swing.JPanel();
        lblAvatarImage = new javax.swing.JLabel();
        btnChooseImage = new javax.swing.JButton();
        // txtAvatarPath (ĐÃ XÓA)

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Cập nhật Hồ sơ ");

        lblAvatar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAvatar.setText("Avatar:");

        lblSoLienHe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSoLienHe.setText("Số liên hệ:");

        txtSoLienHe.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblDiaChi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblDiaChi.setText("Địa chỉ:");

        txtDiaChi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblNoiLamViec.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNoiLamViec.setText("Nơi làm việc:");

        txtNoiLamViec.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSave.setText("Lưu Thay Đổi");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnCancel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCancel.setText("Hủy Bỏ");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        jPanelAvatar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));
        jPanelAvatar.setPreferredSize(new java.awt.Dimension(120, 120));

        lblAvatarImage.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblAvatarImage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAvatarImage.setText("[Chưa có ảnh]");

        javax.swing.GroupLayout jPanelAvatarLayout = new javax.swing.GroupLayout(jPanelAvatar);
        jPanelAvatar.setLayout(jPanelAvatarLayout);
        jPanelAvatarLayout.setHorizontalGroup(
            jPanelAvatarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblAvatarImage, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
        );
        jPanelAvatarLayout.setVerticalGroup(
            jPanelAvatarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblAvatarImage, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
        );

        btnChooseImage.setText("Chọn ảnh...");
        btnChooseImage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChooseImageActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 110, Short.MAX_VALUE)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblNoiLamViec, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                            .addComponent(lblDiaChi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblSoLienHe, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblAvatar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtSoLienHe)
                            .addComponent(txtDiaChi)
                            .addComponent(txtNoiLamViec)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanelAvatar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnChooseImage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitle)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAvatar)
                    .addComponent(jPanelAvatar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnChooseImage))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSoLienHe)
                    .addComponent(txtSoLienHe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDiaChi)
                    .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNoiLamViec)
                    .addComponent(txtNoiLamViec, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    //Controller: Xử lý nút Hủy bỏ
    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {                                          
        this.dispose(); 
    }                                         


    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {                                        
        // 1. (View) Lấy dữ liệu
        String soLienHe = txtSoLienHe.getText().trim();
        String diaChi = txtDiaChi.getText().trim();
        String noiLamViec = txtNoiLamViec.getText().trim();
        
        // 2. (Controller) Cập nhật thực thể 'currentProfile' (Model)
        // (currentProfile.avatar đã được cập nhật khi nhấn "Chọn ảnh")
        currentProfile.setSoLienHe(soLienHe);
        currentProfile.setDiaChi(diaChi);
        currentProfile.setNoiLamViec(noiLamViec);
        
        // 3. (Controller) Gọi DAO (Persistence)
        boolean success = profileDAO.saveOrUpdate(currentProfile);
        
        // 4. (Controller) Cập nhật View (Thông báo)
        if (success) {
            JOptionPane.showMessageDialog(this, "Cập nhật hồ sơ thành công!");
            this.dispose(); 
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật hồ sơ thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }                                       

    private void btnChooseImageActionPerformed(java.awt.event.ActionEvent evt) {                                               
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter imageFilter = new FileNameExtensionFilter(
                "Hình ảnh (jpg, png, gif)", "jpg", "png", "gif");
        fileChooser.setFileFilter(imageFilter);
        
        int result = fileChooser.showOpenDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            // 1. (View) Lấy đường dẫn file
            File selectedFile = fileChooser.getSelectedFile();
            String path = selectedFile.getAbsolutePath();
            
            // 2. (Controller) Cập nhật Thực thể (Model)
            currentProfile.setAvatar(path);             
            displayImage(path); 
        }
    }                                              
                    
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnChooseImage;
    private javax.swing.JButton btnSave;
    private javax.swing.JPanel jPanelAvatar;
    private javax.swing.JLabel lblAvatar;
    private javax.swing.JLabel lblAvatarImage;
    private javax.swing.JLabel lblDiaChi;
    private javax.swing.JLabel lblNoiLamViec;
    private javax.swing.JLabel lblSoLienHe;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtNoiLamViec;
    private javax.swing.JTextField txtSoLienHe;                
}