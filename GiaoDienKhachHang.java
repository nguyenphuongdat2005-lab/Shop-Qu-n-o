package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import manager.HeThongQuanLy;
import model.DonHang;
import model.TaiKhoan;

public class GiaoDienKhachHang extends JPanel {
    private final Runnable khiCapNhatHoSo;
    private final JLabel lblTaiKhoan = new JLabel();
    private final JLabel lblLichSu = new JLabel();
    private final JTextField txtHoTen = new JTextField(24);
    private final JTextField txtSoDienThoai = new JTextField(24);
    private final JTextField txtDiaChi = new JTextField(24);

    public GiaoDienKhachHang(Runnable khiCapNhatHoSo) {
        this.khiCapNhatHoSo = khiCapNhatHoSo;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        khoiTaoGiaoDien();
        lamMoiHoSo();
    }

    private void khoiTaoGiaoDien() {
        JLabel lblTieuDe = new JLabel("THÔNG TIN KHÁCH HÀNG");
        lblTieuDe.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblTieuDe, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(new JLabel("Tên đăng nhập:"), gbc);
        gbc.gridx = 1;
        lblTaiKhoan.setFont(new Font("SansSerif", Font.BOLD, 13));
        form.add(lblTaiKhoan, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(new JLabel("Họ và tên:"), gbc);
        gbc.gridx = 1;
        form.add(txtHoTen, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(new JLabel("Số điện thoại:"), gbc);
        gbc.gridx = 1;
        form.add(txtSoDienThoai, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        form.add(new JLabel("Địa chỉ mặc định:"), gbc);
        gbc.gridx = 1;
        form.add(txtDiaChi, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        form.add(new JLabel("Lịch sử mua hàng:"), gbc);
        gbc.gridx = 1;
        lblLichSu.setFont(new Font("SansSerif", Font.BOLD, 13));
        form.add(lblLichSu, gbc);

        add(form, BorderLayout.CENTER);

        JPanel thanhDuoi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnLuu = new JButton("Lưu thay đổi");
        btnLuu.addActionListener(e -> luuThayDoi());
        thanhDuoi.add(btnLuu);
        add(thanhDuoi, BorderLayout.SOUTH);
    }

    public void lamMoiHoSo() {
        TaiKhoan tk = HeThongQuanLy.getInstance().getTaiKhoanHienTai();
        if (tk != null) {
            lblTaiKhoan.setText(tk.getTenDangNhap() + " (" + tk.getVaiTro().getTenHienThi() + ")");
            txtHoTen.setText(tk.getHoTen());
            txtSoDienThoai.setText(tk.getSoDienThoai());
            txtDiaChi.setText(tk.getDiaChi());
        }
        List<DonHang> donCuaKhach = HeThongQuanLy.getInstance().getDonHangCuaTaiKhoanHienTai();
        long daGiao = donCuaKhach.stream().filter(d -> "Đã giao".equals(d.getTrangThai())).count();
        lblLichSu.setText(donCuaKhach.size() + " đơn (" + daGiao + " đơn đã giao)");
    }

    private void luuThayDoi() {
        TaiKhoan tk = HeThongQuanLy.getInstance().getTaiKhoanHienTai();
        if (tk == null) {
            return;
        }
        tk.setHoTen(txtHoTen.getText().trim());
        tk.setSoDienThoai(txtSoDienThoai.getText().trim());
        tk.setDiaChi(txtDiaChi.getText().trim());
        if (khiCapNhatHoSo != null) {
            khiCapNhatHoSo.run();
        }
        JOptionPane.showMessageDialog(this, "Đã cập nhật thông tin khách hàng!");
    }
}