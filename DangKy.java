package ui;

import java.awt.BorderLayout;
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

public class DangKy extends JFrame {
    private final JFrame manHinhCha;
    private final JTextField txtTenDangNhap = new JTextField(18);
    private final JPasswordField txtMatKhau = new JPasswordField(18);
    private final JTextField txtHoTen = new JTextField(18);
    private final JTextField txtSoDienThoai = new JTextField(18);
    private final JTextField txtDiaChi = new JTextField(18);

    public DangKy(JFrame manHinhCha) {
        this.manHinhCha = manHinhCha;
        setTitle("Đăng Ký Tài Khoản Khách Hàng");
        setSize(450, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        khoiTaoGiaoDien();
    }

    private void khoiTaoGiaoDien() {
        setLayout(new BorderLayout(10, 10));

        JLabel lblTieuDe = new JLabel("ĐĂNG KÝ KHÁCH HÀNG MỚI", SwingConstants.CENTER);
        lblTieuDe.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTieuDe.setBorder(BorderFactory.createEmptyBorder(14, 10, 6, 10));
        add(lblTieuDe, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(8, 24, 8, 24));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        themDong(form, gbc, 0, "Tên đăng nhập *:", txtTenDangNhap);
        themDong(form, gbc, 1, "Mật khẩu *:", txtMatKhau);
        themDong(form, gbc, 2, "Họ và tên:", txtHoTen);
        themDong(form, gbc, 3, "Số điện thoại:", txtSoDienThoai);
        themDong(form, gbc, 4, "Địa chỉ:", txtDiaChi);

        add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton btnTao = new JButton("Tạo tài khoản");
        JButton btnQuayLai = new JButton("Quay lại");

        btnTao.addActionListener(e -> xuLyDangKy());
        btnQuayLai.addActionListener(e -> quayLaiDangNhap());

        buttons.add(btnTao);
        buttons.add(btnQuayLai);
        add(buttons, BorderLayout.SOUTH);
    }

    private void themDong(JPanel panel, GridBagConstraints gbc, int row, String label, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }

    private void xuLyDangKy() {
        String user = txtTenDangNhap.getText();
        String pass = new String(txtMatKhau.getPassword());
        if (user.isBlank() || pass.isBlank()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
            return;
        }
        boolean thanhCong = HeThongQuanLy.getInstance().dangKy(
                user, pass, txtHoTen.getText(), txtSoDienThoai.getText(), txtDiaChi.getText()
        );
        if (thanhCong) {
            JOptionPane.showMessageDialog(this, "Đăng ký tài khoản khách hàng thành công!");
            quayLaiDangNhap();
        } else {
            JOptionPane.showMessageDialog(this, "Tên đăng nhập đã tồn tại!", "Thông báo", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void quayLaiDangNhap() {
        if (manHinhCha != null) {
            manHinhCha.setVisible(true);
        } else {
            new DangNhap().setVisible(true);
        }
        dispose();
    }
}