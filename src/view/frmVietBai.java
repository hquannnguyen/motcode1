package view;

import dao.PostDAO;
import dao.PostTagDAO;
import dao.TagDAO;
import entity.Post;
import entity.Post_Tag;
import entity.Tag;
import java.awt.Frame; 
import java.util.List;
import javax.swing.JOptionPane;

public class frmVietBai extends javax.swing.JDialog {

    private Post currentPost;
    private PostDAO postDAO;
    private TagDAO tagDAO;
    private PostTagDAO postTagDAO;
    private String userRole; 

   
    public frmVietBai(java.awt.Frame parent, boolean modal, Post post, String role) {
        super(parent, modal);
        initComponents();
        
        this.currentPost = post;
        this.userRole = role; 
        
        // Khởi tạo các DAO
        this.postDAO = new PostDAO();
        this.tagDAO = new TagDAO();
        this.postTagDAO = new PostTagDAO();
        
        setLocationRelativeTo(parent);
        
        loadPostData();
        configureFormForRole(); 
    }

   
    private void loadPostData() {
        if (currentPost.getPostId() != 0) { 
            setTitle("Chi tiết bài viết: " + currentPost.getTitle());
            txtTitle.setText(currentPost.getTitle());
            txtContent.setText(currentPost.getContent());
            
            // Tải thẻ (Tags)
            List<Tag> tags = tagDAO.findTagsByPostId(currentPost.getPostId());
            StringBuilder tagString = new StringBuilder();
            for (Tag tag : tags) {
                tagString.append(tag.getTagName()).append(", ");
            }
            if (tagString.length() > 0) {
                txtTags.setText(tagString.substring(0, tagString.length() - 2));
            }
        } else {
            setTitle("Tạo bài viết mới");
        }
    }

  
    private void configureFormForRole() {
        if ("Author".equals(userRole)) {
            
            btnAdminApprove.setVisible(false);
            btnAdminReject.setVisible(false);
            
            // Chỉ cho phép sửa nếu là "Nháp" hoặc "Bị từ chối"
            boolean canEdit = "Nháp".equals(currentPost.getStatus()) || "Bị từ chối".equals(currentPost.getStatus()) || currentPost.getPostId() == 0;
            txtTitle.setEditable(canEdit);
            txtContent.setEditable(canEdit);
            txtTags.setEditable(canEdit);
            btnSaveDraft.setEnabled(canEdit);
            btnSubmitReview.setEnabled(canEdit);

        } else if ("Admin".equals(userRole)) {
            btnSaveDraft.setVisible(false);
            btnSubmitReview.setVisible(false);
            
            // Admin không được sửa nội dung
            txtTitle.setEditable(false);
            txtContent.setEditable(false);
            txtTags.setEditable(false);
            
            // Chỉ hiển thị nút duyệt/từ chối nếu bài đang "Chờ duyệt"
            boolean isPending = "Chờ duyệt".equals(currentPost.getStatus());
            btnAdminApprove.setVisible(isPending);
            btnAdminReject.setVisible(isPending);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        txtTitle = new javax.swing.JTextField();
        lblContent = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtContent = new javax.swing.JTextArea();
        lblTags = new javax.swing.JLabel();
        txtTags = new javax.swing.JTextField();
        btnSaveDraft = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        lblTagInfo = new javax.swing.JLabel();
        btnSubmitReview = new javax.swing.JButton();
        jPanelAdminActions = new javax.swing.JPanel();
        btnAdminApprove = new javax.swing.JButton();
        btnAdminReject = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTitle.setText("Tiêu đề bài viết:");

        txtTitle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblContent.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblContent.setText("Nội dung:");

        txtContent.setColumns(20);
        txtContent.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtContent.setLineWrap(true);
        txtContent.setRows(5);
        txtContent.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtContent);

        lblTags.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTags.setText("Thẻ (Tags):");

        txtTags.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btnSaveDraft.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSaveDraft.setText("Lưu nháp");
        btnSaveDraft.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveDraftActionPerformed(evt);
            }
        });

        btnCancel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCancel.setText("Hủy");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        lblTagInfo.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblTagInfo.setText("Các thẻ cách nhau bằng dấu phẩy ( , )");

        btnSubmitReview.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSubmitReview.setText("Gửi kiểm duyệt");
        btnSubmitReview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitReviewActionPerformed(evt);
            }
        });

        jPanelAdminActions.setLayout(new java.awt.GridLayout(1, 0, 10, 0));

        btnAdminApprove.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAdminApprove.setText("Phê Duyệt");
        btnAdminApprove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdminApproveActionPerformed(evt);
            }
        });
        jPanelAdminActions.add(btnAdminApprove);

        btnAdminReject.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnAdminReject.setText("Từ Chối");
        btnAdminReject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdminRejectActionPerformed(evt);
            }
        });
        jPanelAdminActions.add(btnAdminReject);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSaveDraft, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSubmitReview)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanelAdminActions, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblTags, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTitle)
                            .addComponent(jScrollPane1)
                            .addComponent(txtTags)
                            .addComponent(lblTagInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(txtTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblContent)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTags)
                    .addComponent(txtTags, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTagInfo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnSaveDraft, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSubmitReview, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanelAdminActions, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {                                          
        this.dispose();
    }                                         

    private boolean savePost(String status) {
        String title = txtTitle.getText().trim();
        String content = txtContent.getText().trim();
        String tagsInput = txtTags.getText().trim();
        
        if (title.isEmpty() || content.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tiêu đề và Nội dung không được để trống.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        currentPost.setTitle(title);
        currentPost.setContent(content);
        currentPost.setStatus(status); 

        Post savedPost = postDAO.saveOrUpdate(currentPost);
        
        if (savedPost == null) {
            JOptionPane.showMessageDialog(this, "Lưu bài viết thất bại.", "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        this.currentPost = savedPost;
        handleSaveTags(tagsInput);
        return true;
    }

    private void handleSaveTags(String tagsInput) {
        postTagDAO.clearTagsForPost(currentPost.getPostId());
        if (tagsInput.isEmpty()) return;
        String[] tagNames = tagsInput.split(",");
        for (String name : tagNames) {
            String tagName = name.trim();
            if (tagName.isEmpty()) continue;
            Tag tag = tagDAO.findOrCreate(tagName);
            if (tag != null) {
                Post_Tag pt = new Post_Tag(currentPost.getPostId(), tag.getTagId());
                postTagDAO.add(pt);
            }
        }
    }
    
    private void btnSaveDraftActionPerformed(java.awt.event.ActionEvent evt) {
        if (savePost("Nháp")) {
            JOptionPane.showMessageDialog(this, "Đã lưu nháp thành công!");
            this.dispose();
        }
    }

    private void btnSubmitReviewActionPerformed(java.awt.event.ActionEvent evt) {
        if (savePost("Chờ duyệt")) {
            JOptionPane.showMessageDialog(this, "Đã gửi bài viết đi kiểm duyệt.");
            this.dispose();
        }
    }

    // --- SỰ KIỆN MỚI CHO NÚT ADMIN ---
    
    // (UC-AD02)
    private void btnAdminApproveActionPerformed(java.awt.event.ActionEvent evt) {                                                
        if (postDAO.updateStatus(currentPost.getPostId(), "Đã xuất bản")) {
            JOptionPane.showMessageDialog(this, "Đã phê duyệt bài viết!");
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Phê duyệt thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }                                               

    // (UC-AD03)
    private void btnAdminRejectActionPerformed(java.awt.event.ActionEvent evt) {                                               
        String reason = JOptionPane.showInputDialog(this, "Nhập lý do từ chối:");
        if (reason == null) return; // Người dùng nhấn Hủy
        if (reason.trim().isEmpty()) {
            reason = "Không có lý do cụ thể.";
        }
        
        if (postDAO.rejectPost(currentPost.getPostId(), reason)) {
            JOptionPane.showMessageDialog(this, "Đã từ chối bài viết!");
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Từ chối thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }                                              

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnAdminApprove;
    private javax.swing.JButton btnAdminReject;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSaveDraft;
    private javax.swing.JButton btnSubmitReview;
    private javax.swing.JPanel jPanelAdminActions;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblContent;
    private javax.swing.JLabel lblTagInfo;
    private javax.swing.JLabel lblTags;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextArea txtContent;
    private javax.swing.JTextField txtTags;
    private javax.swing.JTextField txtTitle;
    // End of variables declaration                   
}