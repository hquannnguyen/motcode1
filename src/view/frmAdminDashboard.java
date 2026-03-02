package view;

import dao.PostDAO;
import dao.UserDAO;
import entity.Post;
import entity.User;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class frmAdminDashboard extends javax.swing.JFrame {

    private User currentUser;
    private UserDAO userDAO;
    private PostDAO postDAO;

    // model cho 2 bảng
    private DefaultTableModel userTableModel;
    private DefaultTableModel postTableModel;

    public frmAdminDashboard(User user) {
        initComponents();
        this.currentUser = user;
        this.userDAO = new UserDAO();
        this.postDAO = new PostDAO();

        userTableModel = new DefaultTableModel(
                new Object[]{"ID", "Username", "Email", "Vai trò", "Trạng thái"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        tblUsers.setModel(userTableModel);
        tblUsers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Cấu hình bảng Posts
        postTableModel = new DefaultTableModel(
                new Object[]{"ID Bài", "Tiêu đề", "Author ID"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblPendingPosts.setModel(postTableModel);
        tblPendingPosts.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        lblWelcome.setText("Admin: " + user.getUsername());
        setLocationRelativeTo(null);

        loadAllUsers();
        loadPendingPosts();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelHeader = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        jTabbedPane = new javax.swing.JTabbedPane();
        jPanelPostManage = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPendingPosts = new javax.swing.JTable();
        btnViewAndModerate = new javax.swing.JButton();
        btnRefreshPosts = new javax.swing.JButton();
        jPanelUserManage = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        btnSetAuthor = new javax.swing.JButton();
        btnSetUser = new javax.swing.JButton();
        btnLock = new javax.swing.JButton();
        btnUnlock = new javax.swing.JButton();
        btnRefreshUsers = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Admin Dashboard");

        jPanelHeader.setBackground(new java.awt.Color(230, 230, 230));
        jPanelHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblWelcome.setText("Admin: [AdminName]");

        btnLogout.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnLogout.setText("Đăng xuất");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelHeaderLayout = new javax.swing.GroupLayout(jPanelHeader);
        jPanelHeader.setLayout(jPanelHeaderLayout);
        jPanelHeaderLayout.setHorizontalGroup(
                jPanelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanelHeaderLayout.createSequentialGroup()
                                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnLogout))
        );
        jPanelHeaderLayout.setVerticalGroup(
                jPanelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblWelcome)
                                .addComponent(btnLogout))
        );

        jTabbedPane.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        tblPendingPosts.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID Bài", "Tiêu đề", "Author ID"}
        ));
        jScrollPane1.setViewportView(tblPendingPosts);
        btnViewAndModerate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnViewAndModerate.setText("Xem chi tiết");
        btnViewAndModerate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewAndModerateActionPerformed(evt);
            }
        });

        btnRefreshPosts.setText("Làm mới");
        btnRefreshPosts.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshPostsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelPostManageLayout = new javax.swing.GroupLayout(jPanelPostManage);
        jPanelPostManage.setLayout(jPanelPostManageLayout);
        jPanelPostManageLayout.setHorizontalGroup(
                jPanelPostManageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 694, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelPostManageLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(btnRefreshPosts)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnViewAndModerate, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE) // Sửa
                                .addContainerGap())
        );
      jPanelPostManageLayout.setVerticalGroup(
        jPanelPostManageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(jPanelPostManageLayout.createSequentialGroup()
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(jPanelPostManageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(btnRefreshPosts, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                .addComponent(btnViewAndModerate, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)) // Sửa
            .addContainerGap())
    );

        jTabbedPane.addTab("Duyệt Bài Viết", jPanelPostManage);

        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Username", "Email", "Vai trò", "Trạng thái"}
        ));
        jScrollPane2.setViewportView(tblUsers);

        btnSetAuthor.setText("Cấp quyền Author");
        btnSetAuthor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetAuthorActionPerformed(evt);
            }
        });

        btnSetUser.setText("Hủy quyền Author");
        btnSetUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetUserActionPerformed(evt);
            }
        });

        btnLock.setText("Khóa Tài khoản");
        btnLock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLockActionPerformed(evt);
            }
        });

        btnUnlock.setText("Mở khóa TK");
        btnUnlock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUnlockActionPerformed(evt);
            }
        });

        btnRefreshUsers.setText("Làm mới");
        btnRefreshUsers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshUsersActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelUserManageLayout = new javax.swing.GroupLayout(jPanelUserManage);
        jPanelUserManage.setLayout(jPanelUserManageLayout);
        jPanelUserManageLayout.setHorizontalGroup(
                jPanelUserManageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 694, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelUserManageLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(btnRefreshUsers)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSetAuthor)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnSetUser)
                                .addGap(30, 30, 30)
                                .addComponent(btnLock)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnUnlock)
                                .addContainerGap())
        );
        jPanelUserManageLayout.setVerticalGroup(
                jPanelUserManageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanelUserManageLayout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanelUserManageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(btnRefreshUsers, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                                        .addComponent(btnSetAuthor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnSetUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnLock, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnUnlock, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addContainerGap())
        );

        jTabbedPane.addTab("Quản lý Người Dùng", jPanelUserManage);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanelHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jTabbedPane)
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTabbedPane))
        );

        pack();
    }// </editor-fold>

    // load dữ liệu 
    private void loadPendingPosts() {
        postTableModel.setRowCount(0); // Xóa dữ liệu cũ
        List<Post> posts = postDAO.findPostsByStatus("Chờ duyệt");
        for (Post post : posts) {
            postTableModel.addRow(new Object[]{
                post.getPostId(),
                post.getTitle(),
                post.getAuthorId()
            });
        }
    }

    private void loadAllUsers() {
        userTableModel.setRowCount(0); 
        List<User> users = userDAO.getAllUsers();
        for (User user : users) {
            userTableModel.addRow(new Object[]{
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getStatus()
            });
        }
    }

    
    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        new frmDangNhap().setVisible(true);
        this.dispose();
    }

    private void btnRefreshPostsActionPerformed(java.awt.event.ActionEvent evt) {
        loadPendingPosts();
    }

    private void btnRefreshUsersActionPerformed(java.awt.event.ActionEvent evt) {
        loadAllUsers();
    }

    private void btnViewAndModerateActionPerformed(java.awt.event.ActionEvent evt) {
        int selectedRow = tblPendingPosts.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một bài viết để xem.");
            return;
        }
        
        int postId = (int) postTableModel.getValueAt(selectedRow, 0);
        
        // Dùng PostDAO để lấy TOÀN BỘ đối tượng Post
        Post postToReview = postDAO.getById(postId); 
        if (postToReview == null) {
            JOptionPane.showMessageDialog(this, "Không thể tải chi tiết bài viết.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        frmVietBai postViewer = new frmVietBai(this, true, postToReview, "Admin");
        postViewer.setVisible(true);
        loadPendingPosts();
    }
 
    //lấy User ID đang chọn
    private int getSelectedUserId() {
        int selectedRow = tblUsers.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một người dùng từ bảng.");
            return -1;
        }
        return (int) userTableModel.getValueAt(selectedRow, 0);
    }

    
    private void btnSetAuthorActionPerformed(java.awt.event.ActionEvent evt) {
        int userId = getSelectedUserId();
        if (userId == -1) {
            return;
        }

        if (userDAO.updateUserRole(userId, "Author")) {
            JOptionPane.showMessageDialog(this, "Cập nhật vai trò thành AUTHOR thành công.");
            loadAllUsers();
        }
    }

    
    private void btnSetUserActionPerformed(java.awt.event.ActionEvent evt) {
        int userId = getSelectedUserId();
        if (userId == -1) {
            return;
        }

        if (userDAO.updateUserRole(userId, "User")) {
            JOptionPane.showMessageDialog(this, "Cập nhật vai trò thành USER thành công.");
            loadAllUsers();
        }
    }

    
    private void btnLockActionPerformed(java.awt.event.ActionEvent evt) {
        int userId = getSelectedUserId();
        if (userId == -1) {
            return;
        }

        if (userDAO.updateUserStatus(userId, "Locked")) {
            JOptionPane.showMessageDialog(this, "Đã KHÓA tài khoản.");
            loadAllUsers();
        }
    }

   
    private void btnUnlockActionPerformed(java.awt.event.ActionEvent evt) {
        int userId = getSelectedUserId();
        if (userId == -1) {
            return;
        }

        if (userDAO.updateUserStatus(userId, "Active")) {
            JOptionPane.showMessageDialog(this, "Đã MỞ KHÓA tài khoản.");
            loadAllUsers();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnApprove;
    private javax.swing.JButton btnLock;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnRefreshPosts;
    private javax.swing.JButton btnRefreshUsers;
    private javax.swing.JButton btnReject;
    private javax.swing.JButton btnSetAuthor;
    private javax.swing.JButton btnSetUser;
    private javax.swing.JButton btnUnlock;
    private javax.swing.JPanel jPanelHeader;
    private javax.swing.JPanel jPanelPostManage;
    private javax.swing.JPanel jPanelUserManage;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JTable tblPendingPosts;
    private javax.swing.JTable tblUsers;
    private javax.swing.JButton btnViewAndModerate;
    // End of variables declaration//GEN-END:variables
}
