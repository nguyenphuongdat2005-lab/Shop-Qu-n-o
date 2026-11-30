package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import manager.HeThongQuanLy;
import model.DonHang;
import model.GioHang;
import model.MucDonHang;
import model.TaiKhoan;

public class GiaoDienGioHang extends JPanel {
    private static final long serialVersionUID = 1L;

    private final Runnable khiDatHangThanhCong;
    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JLabel lblTongTien = new JLabel("Tổng tiền: 0 đ");

    public GiaoDienGioHang(Runnable khiDatHangThanhCong) {
        this.khiDatHangThanhCong = khiDatHangThanhCong;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        String[] cot = {"Mã SP", "Tên sản phẩm", "Đơn giá", "Số lượng", "Thành tiền"};
        tableModel = new DefaultTableModel(cot, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel thanhDuoi = new JPanel(new BorderLayout());
        thanhDuoi.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        lblTongTien.setFont(new Font("SansSerif", Font.BOLD, 15));
        thanhDuoi.add(lblTongTien, BorderLayout.WEST);

        JPanel nutThaoTac = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton btnTang = new JButton("+ Tăng SL");
        JButton btnGiam = new JButton("- Giảm SL");
        JButton btnXoa = new JButton("Xóa");
        JButton btnDatHang = new JButton("Đặt hàng");

        btnTang.addActionListener(e -> dieuChinhSoLuong(1));
        btnGiam.addActionListener(e -> dieuChinhSoLuong(-1));
        btnXoa.addActionListener(e -> xoaMucChon());
        btnDatHang.addActionListener(e -> xuLyDatHang());

        nutThaoTac.add(btnTang);
        nutThaoTac.add(btnGiam);
        nutThaoTac.add(btnXoa);
        nutThaoTac.add(btnDatHang);
        thanhDuoi.add(nutThaoTac, BorderLayout.EAST);

        add(thanhDuoi, BorderLayout.SOUTH);
        lamMoiGioHang();
    }

    public void lamMoiGioHang() {
        tableModel.setRowCount(0);
        GioHang gh = HeThongQuanLy.getInstance().getGioHang();
        for (MucDonHang muc : gh.getDanhSachMuc()) {
            tableModel.addRow(new Object[]{
                muc.getSanPham().getMaSp(),
                muc.getSanPham().getTenSp(),
                muc.getSanPham().getGiaDinhDang(),
                muc.getSoLuong(),
                muc.getThanhTienDinhDang()
            });
        }
        lblTongTien.setText("Tổng tiền: " + gh.getTongTienDinhDang());
    }

    private void dieuChinhSoLuong(int chenhLech) {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một sản phẩm trong giỏ!");
            return;
        }
        String maSp = (String) tableModel.getValueAt(row, 0);
        int slHienTai = (int) tableModel.getValueAt(row, 3);
        boolean ok = HeThongQuanLy.getInstance().getGioHang().capNhatSoLuong(maSp, slHienTai + chenhLech);
        if (!ok && chenhLech > 0) {
            JOptionPane.showMessageDialog(this, "Vượt quá số lượng tồn kho!");
        }
        lamMoiGioHang();
        if (khiDatHangThanhCong != null) {
            khiDatHangThanhCong.run();
        }
    }

    private void xoaMucChon() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một sản phẩm để xóa!");
            return;
        }
        String maSp = (String) tableModel.getValueAt(row, 0);
        HeThongQuanLy.getInstance().getGioHang().xoaSanPham(maSp);
        lamMoiGioHang();
        if (khiDatHangThanhCong != null) {
            khiDatHangThanhCong.run();
        }
    }

    private void xuLyDatHang() {
        GioHang gh = HeThongQuanLy.getInstance().getGioHang();
        if (gh.rong()) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng đang trống!");
            return;
        }
        TaiKhoan tk = HeThongQuanLy.getInstance().getTaiKhoanHienTai();
        String tenMacDinh = tk != null ? tk.getHoTen() : "";
        String sdtMacDinh = tk != null ? tk.getSoDienThoai() : "";
        String diaChiMacDinh = tk != null ? tk.getDiaChi() : "";

        String nguoiNhan = JOptionPane.showInputDialog(this, "Tên người nhận:", tenMacDinh);
        if (nguoiNhan == null || nguoiNhan.isBlank()) {
            return;
        }
        String sdt = JOptionPane.showInputDialog(this, "Số điện thoại nhận hàng:", sdtMacDinh);
        if (sdt == null || sdt.isBlank()) {
            return;
        }
        String diaChi = JOptionPane.showInputDialog(this, "Địa chỉ giao hàng:", diaChiMacDinh);
        if (diaChi == null || diaChi.isBlank()) {
            return;
        }

        DonHang don = HeThongQuanLy.getInstance().datHang(nguoiNhan.trim(), sdt.trim(), diaChi.trim());
        if (don != null) {
            JOptionPane.showMessageDialog(this, "Đặt hàng thành công! Mã đơn: " + don.getMaDon());
            lamMoiGioHang();
            if (khiDatHangThanhCong != null) {
                khiDatHangThanhCong.run();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Không thể đặt hàng, vui lòng kiểm tra tồn kho!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}