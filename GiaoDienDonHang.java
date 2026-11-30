package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import java.util.Locale;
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
import model.MucDonHang;

public class GiaoDienDonHang extends JPanel {
    private static final long serialVersionUID = 1L;

    private final Runnable khiDonHangCapNhat;
    private final DefaultTableModel tableModel;
    private final JTable table;
    private final JLabel lblThongKe = new JLabel();

    public GiaoDienDonHang(Runnable khiDonHangCapNhat) {
        this.khiDonHangCapNhat = khiDonHangCapNhat;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JLabel lblTieuDe = new JLabel("LỊCH SỬ MUA HÀNG (ĐƠN CŨ & ĐƠN MỚI)");
        lblTieuDe.setFont(new Font("SansSerif", Font.BOLD, 15));
        add(lblTieuDe, BorderLayout.NORTH);

        String[] cot = {"Mã đơn", "Ngày đặt", "Người nhận", "Địa chỉ", "Tổng tiền", "Trạng thái"};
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
        thanhDuoi.add(lblThongKe, BorderLayout.WEST);

        JPanel nutBam = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton btnChiTiet = new JButton("Xem chi tiết");
        JButton btnHuy = new JButton("Hủy đơn");
        JButton btnLamMoi = new JButton("Làm mới");

        btnChiTiet.addActionListener(e -> xemChiTietDon());
        btnHuy.addActionListener(e -> huyDonDangChon());
        btnLamMoi.addActionListener(e -> lamMoiDonHang());

        nutBam.add(btnChiTiet);
        nutBam.add(btnHuy);
        nutBam.add(btnLamMoi);
        thanhDuoi.add(nutBam, BorderLayout.EAST);

        add(thanhDuoi, BorderLayout.SOUTH);

        lamMoiDonHang();
    }

    public void lamMoiDonHang() {
        tableModel.setRowCount(0);
        List<DonHang> danhSach = HeThongQuanLy.getInstance().getDonHangCuaTaiKhoanHienTai();
        double tongChiTieu = 0;
        for (DonHang dh : danhSach) {
            tableModel.addRow(new Object[]{
                dh.getMaDon(),
                dh.getNgayDat(),
                dh.getTenNguoiNhan(),
                dh.getDiaChiGiao(),
                dh.getTongTienDinhDang(),
                dh.getTrangThai()
            });
            if (!"Đã hủy".equals(dh.getTrangThai())) {
                tongChiTieu += dh.getTongTien();
            }
        }
        String chiTieuFmt = String.format(Locale.of("vi", "VN"), "%,.0f đ", tongChiTieu);
        lblThongKe.setText("Tổng đơn: " + danhSach.size() + " | Chi tiêu hợp lệ: " + chiTieuFmt);
    }

    private DonHang layDonDangChon() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một đơn hàng!");
            return null;
        }
        String maDon = (String) tableModel.getValueAt(row, 0);
        for (DonHang dh : HeThongQuanLy.getInstance().getDonHangCuaTaiKhoanHienTai()) {
            if (dh.getMaDon().equals(maDon)) {
                return dh;
            }
        }
        return null;
    }

    private void xemChiTietDon() {
        DonHang dh = layDonDangChon();
        if (dh == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Mã đơn: ").append(dh.getMaDon()).append("\n");
        sb.append("Ngày đặt: ").append(dh.getNgayDat()).append("\n");
        sb.append("Người nhận: ").append(dh.getTenNguoiNhan()).append(" (").append(dh.getSoDienThoai()).append(")\n");
        sb.append("Địa chỉ: ").append(dh.getDiaChiGiao()).append("\n");
        sb.append("Trạng thái: ").append(dh.getTrangThai()).append("\n\n");
        sb.append("Danh sách sản phẩm:\n");
        for (MucDonHang muc : dh.getDanhSachSanPham()) {
            sb.append("- ").append(muc.getSanPham().getTenSp())
              .append(" x").append(muc.getSoLuong())
              .append(" = ").append(muc.getThanhTienDinhDang()).append("\n");
        }
        sb.append("\nTổng cộng: ").append(dh.getTongTienDinhDang());

        JOptionPane.showMessageDialog(this, sb.toString(), "Chi tiết đơn hàng", JOptionPane.INFORMATION_MESSAGE);
    }

    private void huyDonDangChon() {
        DonHang dh = layDonDangChon();
        if (dh == null) {
            return;
        }
        int xacNhan = JOptionPane.showConfirmDialog(
                this, "Bạn có chắc muốn hủy đơn " + dh.getMaDon() + "?", "Xác nhận", JOptionPane.YES_NO_OPTION
        );
        if (xacNhan == JOptionPane.YES_OPTION) {
            if (HeThongQuanLy.getInstance().huyDonHang(dh.getMaDon())) {
                lamMoiDonHang();
                if (khiDonHangCapNhat != null) {
                    khiDonHangCapNhat.run();
                }
                JOptionPane.showMessageDialog(this, "Đã hủy đơn hàng và hoàn tồn kho.");
            } else {
                JOptionPane.showMessageDialog(this, "Chỉ có thể hủy đơn ở trạng thái 'Đã xác nhận'.");
            }
        }
    }
}