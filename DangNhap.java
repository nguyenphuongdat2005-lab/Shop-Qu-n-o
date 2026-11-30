package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import manager.HeThongQuanLy;
// thông tin tự điền 
public class DangNhap extends JFrame {
    private final JTextField txtTenDangNhap = new JTextField(18);
    private final JPasswordField txtMatKhau = new JPasswordField(18);

    public DangNhap() {
        setTitle("Đăng Nhập - Hệ Thống Bán Hàng Thời Trang");
        setSize(440, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        khoiTaoGiaoDien();
    }

    private void khoiTaoGiaoDien() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTieuDe = new JLabel("ĐĂNG NHẬP HỆ THỐNG", SwingConstants.CENTER);
        lblTieuDe.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTieuDe.setBorder(BorderFactory.createEmptyBorder(16, 10, 6, 10));
        add(lblTieuDe, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Tên đăng nhập:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(txtTenDangNhap, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(new JLabel("Mật khẩu:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(txtMatKhau, gbc);
// nổi bật 
        JLabel lblGoiY = new JLabel("<html>Ví dụ: <b>khach</b> / 123456<br/>Quản trị viên: <b>admin</b> / 123</html>");
        lblGoiY.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblGoiY.setForeground(new Color(90, 90, 90));
        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(lblGoiY, gbc);
//
        add(formPanel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnDangNhap = new JButton("Đăng nhập");
        JButton btnDangKy = new JButton("Đăng ký khách");

        btnDangNhap.addActionListener(e -> xuLyDangNhap());
        btnDangKy.addActionListener(e -> {
            new DangKy(this).setVisible(true);
            setVisible(false);
        });

        getRootPane().setDefaultButton(btnDangNhap);
        btnPanel.add(btnDangNhap);
        btnPanel.add(btnDangKy);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void xuLyDangNhap() {
        String user = txtTenDangNhap.getText();
        String pass = new String(txtMatKhau.getPassword());
        if (HeThongQuanLy.getInstance().dangNhap(user, pass)) {
            new TrangChu().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Sai tên đăng nhập hoặc mật khẩu!", "Lỗi đăng nhập", JOptionPane.ERROR_MESSAGE);
        }
    }
}