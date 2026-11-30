package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import manager.HeThongQuanLy;
import model.TaiKhoan;

public class TrangChu extends JFrame {
    private final JLabel lblXinChao = new JLabel();
    private final JTabbedPane tabbedPane = new JTabbedPane();

    private GiaoDienSanPham giaoDienSanPham;
    private GiaoDienGioHang giaoDienGioHang;
    private GiaoDienDonHang giaoDienDonHang;
    private GiaoDienKhachHang giaoDienKhachHang;
    private GiaoDienQuanTri giaoDienQuanTri;

    public TrangChu() {
        setTitle("Trang Chủ - Quản Lý Bán Hàng Thời Trang");
        setSize(1080, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        khoiTaoGiaoDien();
        lamMoiTieuDe();
    }

    private void khoiTaoGiaoDien() {
        setLayout(new BorderLayout(6, 6));

        JPanel thanhTren = new JPanel(new BorderLayout());
        thanhTren.setBorder(BorderFactory.createEmptyBorder(10, 14, 6, 14));

        lblXinChao.setFont(new Font("SansSerif", Font.BOLD, 15));
        thanhTren.add(lblXinChao, BorderLayout.WEST);

        JPanel phaiTren = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton btnDangXuat = new JButton("Đăng xuất");
        btnDangXuat.addActionListener(e -> {
            HeThongQuanLy.getInstance().dangXuat();
            new DangNhap().setVisible(true);
            dispose();
        });
        phaiTren.add(btnDangXuat);
        thanhTren.add(phaiTren, BorderLayout.EAST);

        add(thanhTren, BorderLayout.NORTH);

        if (HeThongQuanLy.getInstance().laQuanTri()) {
            giaoDienQuanTri = new GiaoDienQuanTri(() -> {
                if (giaoDienSanPham != null) {
                    giaoDienSanPham.lamMoiSanPham();
                }
            });
            tabbedPane.addTab("Quản trị hệ thống (Admin)", giaoDienQuanTri);
            tabbedPane.addChangeListener(e -> {
                if (tabbedPane.getSelectedIndex() == 0) {
                    giaoDienQuanTri.lamMoiTatCa();
                }
            });
        } else {
            giaoDienSanPham = new GiaoDienSanPham(() -> {
                giaoDienGioHang.lamMoiGioHang();
                capNhatTieuDeTabGioHang();
            });
            giaoDienGioHang = new GiaoDienGioHang(() -> {
                giaoDienSanPham.lamMoiSanPham();
                giaoDienDonHang.lamMoiDonHang();
                giaoDienKhachHang.lamMoiHoSo();
                capNhatTieuDeTabGioHang();
            });
            giaoDienDonHang = new GiaoDienDonHang(() -> {
                giaoDienSanPham.lamMoiSanPham();
                giaoDienKhachHang.lamMoiHoSo();
            });
            giaoDienKhachHang = new GiaoDienKhachHang(this::lamMoiTieuDe);

            tabbedPane.addTab("Sản phẩm", giaoDienSanPham);
            tabbedPane.addTab("Giỏ hàng (0)", giaoDienGioHang);
            tabbedPane.addTab("Lịch sử mua hàng", giaoDienDonHang);
            tabbedPane.addTab("Thông tin khách hàng", giaoDienKhachHang);

            tabbedPane.addChangeListener(e -> {
                int idx = tabbedPane.getSelectedIndex();
                if (idx == 0) {
                    giaoDienSanPham.lamMoiSanPham();
                } else if (idx == 1) {
                    giaoDienGioHang.lamMoiGioHang();
                } else if (idx == 2) {
                    giaoDienDonHang.lamMoiDonHang();
                } else if (idx == 3) {
                    giaoDienKhachHang.lamMoiHoSo();
                }
            });
            capNhatTieuDeTabGioHang();
        }

        add(tabbedPane, BorderLayout.CENTER);
    }

    private void lamMoiTieuDe() {
        TaiKhoan tk = HeThongQuanLy.getInstance().getTaiKhoanHienTai();
        String ten = (tk != null && tk.getHoTen() != null && !tk.getHoTen().isBlank())
                ? tk.getHoTen()
                : (tk != null ? tk.getTenDangNhap() : "Khách");
        String vaiTro = tk != null ? " [" + tk.getVaiTro().getTenHienThi() + "]" : "";
        lblXinChao.setText("Xin chào, " + ten + vaiTro);
    }

    private void capNhatTieuDeTabGioHang() {
        if (tabbedPane.getTabCount() > 1) {
            int soLuong = HeThongQuanLy.getInstance().getGioHang().getTongSoLuong();
            tabbedPane.setTitleAt(1, "Giỏ hàng (" + soLuong + ")");
        }
    }
}