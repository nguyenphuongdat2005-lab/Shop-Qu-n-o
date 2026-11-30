package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import manager.HeThongQuanLy;
import model.DonHang;
import model.MucDonHang;
import model.SanPham;

public class GiaoDienQuanTri extends JPanel {
    private static final long serialVersionUID = 1L;

    private final Runnable khiDuLieuThayDoi;

    private final DefaultTableModel modelSanPham;
    private final JTable bangSanPham;
    private final JTextField txtTenSp = new JTextField(16);
    private final JTextField txtDanhMuc = new JTextField("Áo Thun & Polo", 14);
    private final JTextField txtGia = new JTextField(10);
    private final JTextField txtTonKho = new JTextField(6);
    private final JTextField txtAnh = new JTextField("polo.jpg", 12);

    private final DefaultTableModel modelDonHang;
    private final JTable bangDonHang;
    private final JComboBox<String> cboTrangThai = new JComboBox<>(
            new String[]{"Đã xác nhận", "Đang giao", "Đã giao", "Đã hủy"}
    );

    public GiaoDienQuanTri(Runnable khiDuLieuThayDoi) {
        this.khiDuLieuThayDoi = khiDuLieuThayDoi;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTabbedPane tabQuanTri = new JTabbedPane();

        // Tab 1: Quản lý sản phẩm
        JPanel panelSp = new JPanel(new BorderLayout(8, 8));
        String[] cotSp = {"Mã SP", "Tên sản phẩm", "Danh mục", "Giá bán", "Tồn kho", "Ảnh"};
        modelSanPham = new DefaultTableModel(cotSp, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bangSanPham = new JTable(modelSanPham);
        bangSanPham.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                doDuLieuSpLenForm();
            }
        });
        panelSp.add(new JScrollPane(bangSanPham), BorderLayout.CENTER);

        JPanel formSp = new JPanel(new GridLayout(2, 5, 8, 6));
        formSp.setBorder(BorderFactory.createTitledBorder("Thông tin sản phẩm"));
        formSp.add(new JLabel("Tên sản phẩm:"));
        formSp.add(new JLabel("Danh mục:"));
        formSp.add(new JLabel("Giá (VNĐ):"));
        formSp.add(new JLabel("Tồn kho:"));
        formSp.add(new JLabel("Tên file ảnh:"));
        formSp.add(txtTenSp);
        formSp.add(txtDanhMuc);
        formSp.add(txtGia);
        formSp.add(txtTonKho);
        formSp.add(txtAnh);

        JPanel nutSp = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnThem = new JButton("Thêm SP");
        JButton btnSua = new JButton("Cập nhật SP");
        JButton btnXoa = new JButton("Xóa SP");
        JButton btnLamTrong = new JButton("Xóa trắng");

        btnThem.addActionListener(e -> themSanPham());
        btnSua.addActionListener(e -> suaSanPham());
        btnXoa.addActionListener(e -> xoaSanPham());
        btnLamTrong.addActionListener(e -> xoaTrangFormSp());

        nutSp.add(btnThem);
        nutSp.add(btnSua);
        nutSp.add(btnXoa);
        nutSp.add(btnLamTrong);

        JPanel duoiSp = new JPanel(new BorderLayout());
        duoiSp.add(formSp, BorderLayout.CENTER);
        duoiSp.add(nutSp, BorderLayout.SOUTH);
        panelSp.add(duoiSp, BorderLayout.SOUTH);

        // Tab 2: Quản lý đơn hàng
        JPanel panelDh = new JPanel(new BorderLayout(8, 8));
        JLabel lblTieuDeDh = new JLabel("TOÀN BỘ ĐƠN HÀNG HỆ THỐNG (LỊCH SỬ CŨ & MỚI)");
        lblTieuDeDh.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelDh.add(lblTieuDeDh, BorderLayout.NORTH);

        String[] cotDh = {"Mã đơn", "Tài khoản", "Ngày đặt", "Người nhận", "Tổng tiền", "Trạng thái"};
        modelDonHang = new DefaultTableModel(cotDh, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bangDonHang = new JTable(modelDonHang);
        panelDh.add(new JScrollPane(bangDonHang), BorderLayout.CENTER);

        JPanel duoiDh = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnXemChiTiet = new JButton("Xem chi tiết");
        duoiDh.add(btnXemChiTiet);
        duoiDh.add(new JLabel("Trạng thái mới:"));
        duoiDh.add(cboTrangThai);
        JButton btnCapNhatTrangThai = new JButton("Cập nhật đơn");

        btnXemChiTiet.addActionListener(e -> xemChiTietDon());
        btnCapNhatTrangThai.addActionListener(e -> capNhatTrangThaiDon());
        duoiDh.add(btnCapNhatTrangThai);
        panelDh.add(duoiDh, BorderLayout.SOUTH);

        tabQuanTri.addTab("Quản lý sản phẩm", panelSp);
        tabQuanTri.addTab("Quản lý đơn hàng", panelDh);
        add(tabQuanTri, BorderLayout.CENTER);

        lamMoiTatCa();
    }

    public void lamMoiTatCa() {
        lamMoiDanhSachSp();
        lamMoiDanhSachDh();
    }

    public void lamMoiDanhSachSp() {
        modelSanPham.setRowCount(0);
        for (SanPham sp : HeThongQuanLy.getInstance().getDanhSachSanPham()) {
            modelSanPham.addRow(new Object[]{
                sp.getMaSp(),
                sp.getTenSp(),
                sp.getDanhMuc(),
                sp.getGiaDinhDang(),
                sp.getTonKho(),
                sp.getDuongDanAnh()
            });
        }
    }

    public void lamMoiDanhSachDh() {
        modelDonHang.setRowCount(0);
        for (DonHang dh : HeThongQuanLy.getInstance().getTatCaDonHang()) {
            modelDonHang.addRow(new Object[]{
                dh.getMaDon(),
                dh.getTenDangNhap(),
                dh.getNgayDat(),
                dh.getTenNguoiNhan(),
                dh.getTongTienDinhDang(),
                dh.getTrangThai()
            });
        }
    }

    private void doDuLieuSpLenForm() {
        int row = bangSanPham.getSelectedRow();
        if (row >= 0) {
            txtTenSp.setText(String.valueOf(modelSanPham.getValueAt(row, 1)));
            txtDanhMuc.setText(String.valueOf(modelSanPham.getValueAt(row, 2)));
            String giaRaw = String.valueOf(modelSanPham.getValueAt(row, 3))
                    .replace("đ", "")
                    .replace(".", "")
                    .replace(",", "")
                    .trim();
            txtGia.setText(giaRaw);
            txtTonKho.setText(String.valueOf(modelSanPham.getValueAt(row, 4)));
            txtAnh.setText(String.valueOf(modelSanPham.getValueAt(row, 5)));
        }
    }

    private void xoaTrangFormSp() {
        bangSanPham.clearSelection();
        txtTenSp.setText("");
        txtDanhMuc.setText("Áo Thun & Polo");
        txtGia.setText("");
        txtTonKho.setText("");
        txtAnh.setText("polo.jpg");
    }

    private void themSanPham() {
        try {
            double gia = Double.parseDouble(txtGia.getText().trim());
            int tonKho = Integer.parseInt(txtTonKho.getText().trim());
            SanPham spMoi = HeThongQuanLy.getInstance().themSanPham(
                    txtTenSp.getText(), txtDanhMuc.getText(), gia, tonKho, txtAnh.getText(), ""
            );
            if (spMoi != null) {
                lamMoiDanhSachSp();
                xoaTrangFormSp();
                if (khiDuLieuThayDoi != null) {
                    khiDuLieuThayDoi.run();
                }
                JOptionPane.showMessageDialog(this, "Đã thêm sản phẩm mới (" + spMoi.getMaSp() + ")!");
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng kiểm tra lại dữ liệu sản phẩm!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Giá và tồn kho phải là số hợp lệ!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaSanPham() {
        int row = bangSanPham.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một sản phẩm cần cập nhật!");
            return;
        }
        String maSp = String.valueOf(modelSanPham.getValueAt(row, 0));
        try {
            double gia = Double.parseDouble(txtGia.getText().trim());
            int tonKho = Integer.parseInt(txtTonKho.getText().trim());
            boolean ok = HeThongQuanLy.getInstance().capNhatSanPham(
                    maSp, txtTenSp.getText(), txtDanhMuc.getText(), gia, tonKho, txtAnh.getText()
            );
            if (ok) {
                lamMoiDanhSachSp();
                if (khiDuLieuThayDoi != null) {
                    khiDuLieuThayDoi.run();
                }
                JOptionPane.showMessageDialog(this, "Đã cập nhật sản phẩm " + maSp + "!");
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Giá và tồn kho phải là số hợp lệ!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaSanPham() {
        int row = bangSanPham.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một sản phẩm cần xóa!");
            return;
        }
        String maSp = String.valueOf(modelSanPham.getValueAt(row, 0));
        int xacNhan = JOptionPane.showConfirmDialog(this, "Xóa sản phẩm " + maSp + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (xacNhan == JOptionPane.YES_OPTION && HeThongQuanLy.getInstance().xoaSanPham(maSp)) {
            lamMoiDanhSachSp();
            xoaTrangFormSp();
            if (khiDuLieuThayDoi != null) {
                khiDuLieuThayDoi.run();
            }
            JOptionPane.showMessageDialog(this, "Đã xóa sản phẩm " + maSp + ".");
        }
    }

    private DonHang layDonDangChon() {
        int row = bangDonHang.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một đơn hàng!");
            return null;
        }
        String maDon = String.valueOf(modelDonHang.getValueAt(row, 0));
        for (DonHang dh : HeThongQuanLy.getInstance().getTatCaDonHang()) {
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
        sb.append("Mã đơn: ").append(dh.getMaDon()).append(" (Tài khoản: ").append(dh.getTenDangNhap()).append(")\n");
        sb.append("Ngày đặt: ").append(dh.getNgayDat()).append("\n");
        sb.append("Người nhận: ").append(dh.getTenNguoiNhan()).append(" - ").append(dh.getSoDienThoai()).append("\n");
        sb.append("Địa chỉ: ").append(dh.getDiaChiGiao()).append("\n");
        sb.append("Trạng thái: ").append(dh.getTrangThai()).append("\n\n");
        for (MucDonHang muc : dh.getDanhSachSanPham()) {
            sb.append("- ").append(muc.getSanPham().getTenSp())
              .append(" x").append(muc.getSoLuong())
              .append(" = ").append(muc.getThanhTienDinhDang()).append("\n");
        }
        sb.append("\nTổng tiền: ").append(dh.getTongTienDinhDang());
        JOptionPane.showMessageDialog(this, sb.toString(), "Chi tiết đơn hàng", JOptionPane.INFORMATION_MESSAGE);
    }

    private void capNhatTrangThaiDon() {
        DonHang dh = layDonDangChon();
        if (dh == null) {
            return;
        }
        String trangThaiMoi = (String) cboTrangThai.getSelectedItem();
        if (HeThongQuanLy.getInstance().capNhatTrangThaiDonHang(dh.getMaDon(), trangThaiMoi)) {
            lamMoiDanhSachDh();
            lamMoiDanhSachSp();
            if (khiDuLieuThayDoi != null) {
                khiDuLieuThayDoi.run();
            }
            JOptionPane.showMessageDialog(this, "Đã cập nhật trạng thái đơn " + dh.getMaDon() + " thành \"" + trangThaiMoi + "\".");
        } else {
            JOptionPane.showMessageDialog(this, "Không thể đổi trạng thái đơn đã hủy!", "Thông báo", JOptionPane.WARNING_MESSAGE);
        }
    }
}