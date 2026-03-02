package blogcode;

import view.frmDangNhap;
import javax.swing.SwingUtilities;


public class MainApp {

    public static void main(String[] args) {
        // Đảm bảo chạy giao diện trên Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Bắt đầu bằng form Đăng nhập
                new frmDangNhap().setVisible(true);
            }
        });
    }
}