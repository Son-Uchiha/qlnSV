import javax.swing.*;
import ui.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Quản lý Nhóm Sinh viên – PTIT");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Bài tập nhóm", new BaiTapNhomPanel());
        tabs.addTab("Sinh viên", new SinhVienPanel());
        tabs.addTab("Phân công & Tìm kiếm", new PhanCongPanel());
        add(tabs, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}