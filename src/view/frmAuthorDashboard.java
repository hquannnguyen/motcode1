package view;

import dao.PostDAO;
import dao.PostTagDAO;
import entity.Post;
import entity.User;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class frmAuthorDashboard extends javax.swing.JFrame {

    private User currentUser; 
    private PostDAO postDAO;
    private DefaultListModel<Post> postListModel;
    
    //  Lưu trạng thái tab hiện tại để tải lại
    private String currentStatusView = "Nháp"; 

    public frmAuthorDashboard(User user) {
        initComponents();
        this.currentUser = user; 
        this.postDAO = new PostDAO();
        this.postListModel = new DefaultListModel<>();
        
        jListPosts.setModel(postListModel);
        
        lblWelcome.setText("Chào mừng, " + currentUser.getUsername() + "!");
        setLocationRelativeTo(null);
        
        // Tải danh sách bài viết nháp làm mặc định
        btnLoadDraftsActionPerformed(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanelHeader = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        btnProfile = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        jPanelNav = new javax.swing.JPanel();
        btnLoadDrafts = new javax.swing.JButton();
        btnLoadWaiting = new javax.swing.JButton();
        btnLoadRejected = new javax.swing.JButton();
        btnLoadPublished = new javax.swing.JButton();
        jPanelMain = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jListPosts = new javax.swing.JList<>();
        btnNewPost = new javax.swing.JButton();
        btnEditPost = new javax.swing.JButton();
        btnDeletePost = new javax.swing.JButton();
        btnViewReason = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Author Dashboard");

        jPanelHeader.setBackground(new java.awt.Color(240, 240, 240));
        jPanelHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblWelcome.setText("Chào mừng, [AuthorName]!");

        btnProfile.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnProfile.setText("Cập nhật Hồ sơ");
        btnProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfileActionPerformed(evt);
            }
        });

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 203, Short.MAX_VALUE)
                .addComponent(btnProfile)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLogout))
        );
        jPanelHeaderLayout.setVerticalGroup(
            jPanelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblWelcome)
                .addComponent(btnProfile)
                .addComponent(btnLogout))
        );

        jPanelNav.setBackground(new java.awt.Color(204, 204, 204));
        jPanelNav.setLayout(new java.awt.GridLayout(1, 0, 10, 0));

        btnLoadDrafts.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLoadDrafts.setText("Bài viết Nháp");
        btnLoadDrafts.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoadDraftsActionPerformed(evt);
            }
        });
        jPanelNav.add(btnLoadDrafts);

        btnLoadWaiting.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLoadWaiting.setText("Bài chờ duyệt");
        btnLoadWaiting.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoadWaitingActionPerformed(evt);
            }
        });
        jPanelNav.add(btnLoadWaiting);

        btnLoadRejected.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLoadRejected.setText("Bài bị từ chối");
        btnLoadRejected.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoadRejectedActionPerformed(evt);
            }
        });
        jPanelNav.add(btnLoadRejected);

        btnLoadPublished.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLoadPublished.setText("Bài đã đăng");
        btnLoadPublished.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoadPublishedActionPerformed(evt);
            }
        });
        jPanelNav.add(btnLoadPublished);

        jListPosts.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jListPosts.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jListPosts.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                jListPostsValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(jListPosts);

        btnNewPost.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnNewPost.setText("Viết bài mới");
        btnNewPost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewPostActionPerformed(evt);
            }
        });

        btnEditPost.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnEditPost.setText("Sửa/Xem");
        btnEditPost.setEnabled(false);
        btnEditPost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditPostActionPerformed(evt);
            }
        });

        btnDeletePost.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnDeletePost.setText("Xóa bài viết");
        btnDeletePost.setEnabled(false);
        btnDeletePost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletePostActionPerformed(evt);
            }
        });

        btnViewReason.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnViewReason.setText("Xem lý do từ chối");
        btnViewReason.setEnabled(false);
        btnViewReason.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewReasonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelMainLayout = new javax.swing.GroupLayout(jPanelMain);
        jPanelMain.setLayout(jPanelMainLayout);
        jPanelMainLayout.setHorizontalGroup(
            jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMainLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 597, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnNewPost, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEditPost, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDeletePost, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnViewReason, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanelMainLayout.setVerticalGroup(
            jPanelMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 335, Short.MAX_VALUE)
            .addGroup(jPanelMainLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnNewPost, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEditPost, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDeletePost, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnViewReason, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanelNav, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
            .addComponent(jPanelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelNav, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    
 
    private void loadPosts(String status) {   
        this.currentStatusView = status;        
        // (Controller) Lấy authorId từ thực thể currentUser
        int authorId = currentUser.getUserId();      
        List<Post> postList = postDAO.findByStatus(authorId, status);       
        //  (Controller) Cập nhật View
        postListModel.clear();
        for (Post post : postList) {
            postListModel.addElement(post);
        }     
        // 5. Cập nhật trạng thái các nút
        updateButtonStates();
    }
    
    private void btnLoadDraftsActionPerformed(java.awt.event.ActionEvent evt) {                                              
        loadPosts("Nháp");
    }                                             

    private void btnLoadWaitingActionPerformed(java.awt.event.ActionEvent evt) {                                               
        loadPosts("Chờ duyệt");
    }                                              

    private void btnLoadRejectedActionPerformed(java.awt.event.ActionEvent evt) {                                                
        loadPosts("Bị từ chối");
    }                                               

    private void btnLoadPublishedActionPerformed(java.awt.event.ActionEvent evt) {                                                 
        loadPosts("Đã xuất bản");
    }                                                

    private void jListPostsValueChanged(javax.swing.event.ListSelectionEvent evt) {                                        
        if (!evt.getValueIsAdjusting()) {
            updateButtonStates();
        }
    }                                       

    //cập nhật trạng thái các nút 
    private void updateButtonStates() {
        Post selectedPost = jListPosts.getSelectedValue();

        if (selectedPost == null) {
            btnEditPost.setEnabled(false);
            btnDeletePost.setEnabled(false);
            btnViewReason.setEnabled(false);
            return;
        }

        String status = selectedPost.getStatus();
        
        //   sửa bài "Nháp" hoặc "Bị từ chối"
        boolean canEdit = "Nháp".equals(status) || "Bị từ chối".equals(status);
        btnEditPost.setEnabled(canEdit);
        
        //  Đổi tên nút Sửa thành "Xem" nếu là bài Chờ duyệt/Đã đăng
        if (!canEdit) {
            btnEditPost.setText("Xem bài viết");
            btnEditPost.setEnabled(true); 
        } else {
            btnEditPost.setText("Sửa bài viết");
        }

        //  Chỉ có thể Xóa bài "Nháp" hoặc "Bị từ chối"
        btnDeletePost.setEnabled(canEdit);

        //  Chỉ có thể "Xem lý do" bài "Bị từ chối"
        btnViewReason.setEnabled("Bị từ chối".equals(status));
    }
   
    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {                                           
        frmCapNhatHoSo profileForm = new frmCapNhatHoSo(this, true, currentUser);
        profileForm.setVisible(true);
    }                                          

   private void btnNewPostActionPerformed(java.awt.event.ActionEvent evt) {                                           
        Post newPost = new Post();
        newPost.setAuthorId(currentUser.getUserId());
        
        frmVietBai postEditor = new frmVietBai(this, true, newPost, "Author"); 
        postEditor.setVisible(true);
        
        loadPosts(this.currentStatusView); 
    }                                        

    // Sửa bài viết
    private void btnEditPostActionPerformed(java.awt.event.ActionEvent evt) {                                            
        Post selectedPost = jListPosts.getSelectedValue();
        if (selectedPost == null) return;
        
        // Sửa: Truyền "Author" làm vai trò
        frmVietBai postEditor = new frmVietBai(this, true, selectedPost, "Author");
        postEditor.setVisible(true);
        
        loadPosts(this.currentStatusView); 
    }                                         

    // Xóa bài viết
    private void btnDeletePostActionPerformed(java.awt.event.ActionEvent evt) {                                              
        Post selectedPost = jListPosts.getSelectedValue();
        if (selectedPost == null) return;

        int confirm = JOptionPane.showConfirmDialog(this, 
                "Bạn có chắc muốn xóa bài viết: '" + selectedPost.getTitle() + "' không?", 
                "Xác nhận xóa", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        PostTagDAO postTagDAO = new PostTagDAO();
        postTagDAO.clearTagsForPost(selectedPost.getPostId());
        boolean success = postDAO.delete(selectedPost.getPostId());
        
        if (success) {
            JOptionPane.showMessageDialog(this, "Đã xóa bài viết thành công.");
            loadPosts(this.currentStatusView); 
        } else {
            JOptionPane.showMessageDialog(this, "Xóa bài viết thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }                                             

    // Xem lý do bài viets bị từ chối
    private void btnViewReasonActionPerformed(java.awt.event.ActionEvent evt) {                                              
        Post selectedPost = jListPosts.getSelectedValue();
        if (selectedPost == null) return;
        
        String reason = selectedPost.getLyDoTuChoi();
        if (reason == null || reason.trim().isEmpty()) {
            reason = "Admin không cung cấp lý do.";
        }
        
        JOptionPane.showMessageDialog(this, reason, "Lý do từ chối cho: " + selectedPost.getTitle(), JOptionPane.INFORMATION_MESSAGE);
    }                                             

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {                                          
        new frmDangNhap().setVisible(true);
        this.dispose();
    }                                         


    // Variables declaration - do not modify                     
    private javax.swing.JButton btnDeletePost;
    private javax.swing.JButton btnEditPost;
    private javax.swing.JButton btnLoadDrafts;
    private javax.swing.JButton btnLoadPublished;
    private javax.swing.JButton btnLoadRejected;
    private javax.swing.JButton btnLoadWaiting;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnNewPost;
    private javax.swing.JButton btnProfile;
    private javax.swing.JButton btnViewReason;
    private javax.swing.JList<Post> jListPosts;
    private javax.swing.JPanel jPanelHeader;
    private javax.swing.JPanel jPanelMain;
    private javax.swing.JPanel jPanelNav;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblWelcome;
    // End of variables declaration                   
}