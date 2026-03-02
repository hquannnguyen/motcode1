package view;

import dao.UserDAO;
import dao.UserProfileDAO; 
import entity.User;
import javax.swing.JOptionPane;


public class frmDangNhap extends javax.swing.JFrame {

    private UserDAO userDAO;
    private UserProfileDAO profileDAO; 

    public frmDangNhap() {
        initComponents();
        this.userDAO = new UserDAO();
        this.profileDAO = new UserProfileDAO(); 
        setLocationRelativeTo(null);
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnDangNhap = new javax.swing.JButton();
        lblSwitchToRegister = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Đăng Nhập");

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Đăng Nhập");

        lblEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEmail.setText("Email:");

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtEmail.setText("huuquannguyen@gmail.com"); // Dữ liệu test

        lblPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPassword.setText("Mật khẩu:");

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPassword.setText("301005"); // Dữ liệu test

        btnDangNhap.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnDangNhap.setText("Đăng Nhập");
        btnDangNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDangNhapActionPerformed(evt);
            }
        });

        lblSwitchToRegister.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSwitchToRegister.setForeground(new java.awt.Color(0, 102, 204));
        lblSwitchToRegister.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSwitchToRegister.setText("Chưa có tài khoản? Đăng ký ngay");
        lblSwitchToRegister.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblSwitchToRegister.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblSwitchToRegisterMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDangNhap, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 222, Short.MAX_VALUE)
                            .addComponent(txtPassword)))
                    .addComponent(lblSwitchToRegister, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(40, 40, 40))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblTitle)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEmail)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPassword)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(btnDangNhap, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblSwitchToRegister)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        



    private void btnDangNhapActionPerformed(java.awt.event.ActionEvent evt) {                                            
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập email và mật khẩu.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        User user = userDAO.login(email, password);

        if (user != null) {
            if (!"Active".equals(user.getStatus())) {
                JOptionPane.showMessageDialog(this, "Tài khoản của bạn đã bị khóa.", "Lỗi Đăng Nhập", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            profileDAO.ensureProfileExists(user.getUserId());

            String role = user.getRole();
            
            if ("Admin".equals(role)) {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công! Chào mừng Admin " + user.getUsername());
                frmAdminDashboard dashboard = new frmAdminDashboard(user);
                dashboard.setVisible(true);
                this.dispose();
                
            } else if ("Author".equals(role)) {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công! Chào mừng Author " + user.getUsername());
                frmAuthorDashboard dashboard = new frmAuthorDashboard(user);
                dashboard.setVisible(true);
                this.dispose();
                
            } else {
                JOptionPane.showMessageDialog(this, "Bạn không có quyền truy cập khu vực này.", "Lỗi Phân Quyền", JOptionPane.ERROR_MESSAGE);
            }
            
        } else {
            JOptionPane.showMessageDialog(this, "Email hoặc mật khẩu không đúng.", "Lỗi Đăng Nhập", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void lblSwitchToRegisterMouseClicked(java.awt.event.MouseEvent evt) {                                                 
        frmDangKy registerForm = new frmDangKy();
        registerForm.setVisible(true);
        this.dispose();
    }                                                

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnDangNhap;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblSwitchToRegister;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JPasswordField txtPassword;
    // End of variables declaration                   
}
