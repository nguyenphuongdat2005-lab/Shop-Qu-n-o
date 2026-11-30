package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import manager.HeThongQuanLy;
import model.SanPham;

public class GiaoDienSanPham extends JPanel {
    private final Runnable khiGioHangThayDoi;
    private final JTextField txtTimKiem = new JTextField(18);
    private final JComboBox<String> cboDanhMuc = new JComboBox<>();
    private final JPanel luoiSanPham = new JPanel(new GridLayout(0, 4, 14, 14));

    public GiaoDienSanPham(Runnable khiGioHangThayDoi) {
        this.khiGioHangThayDoi = khiGioHangThayDoi;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        khoiTaoGiaoDien();
        lamMoiSanPham();
    }

    private void khoiTaoGiaoDien() {
        JPanel thanhTren = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        thanhTren.add(new JLabel("Danh mục:"));
        napLaiDanhMuc();
        thanhTren.add(cboDanhMuc);

        thanhTren.add(new JLabel("Tìm kiếm:"));
        thanhTren.add(txtTimKiem);

        JButton btnLoc = new JButton("Lọc");
        JButton btnDatLai = new JButton("Đặt lại");

        btnLoc.addActionListener(e -> lamMoiSanPham());
        cboDanhMuc.addActionListener(e -> lamMoiSanPham());
        btnDatLai.addActionListener(e -> {
            txtTimKiem.setText("");
            cboDanhMuc.setSelectedIndex(0);
            lamMoiSanPham();
        });

        thanhTren.add(btnLoc);
        thanhTren.add(btnDatLai);
        add(thanhTren, BorderLayout.NORTH);

        luoiSanPham.setBackground(Color.WHITE);
        JPanel bocNgoai = new JPanel(new BorderLayout());
        bocNgoai.setBackground(Color.WHITE);
        bocNgoai.add(luoiSanPham, BorderLayout.NORTH);

        JScrollPane cuon = new JScrollPane(bocNgoai);
        cuon.getVerticalScrollBar().setUnitIncrement(16);
        add(cuon, BorderLayout.CENTER);
    }

    public void napLaiDanhMuc() {
        String dangChon = (String) cboDanhMuc.getSelectedItem();
        cboDanhMuc.removeAllItems();
        for (String dm : HeThongQuanLy.getInstance().getDanhMuc()) {
            cboDanhMuc.addItem(dm);
        }
        if (dangChon != null) {
            cboDanhMuc.setSelectedItem(dangChon);
        }
    }

    public void lamMoiSanPham() {
        napLaiDanhMuc();
        luoiSanPham.removeAll();
        List<SanPham> danhSach = HeThongQuanLy.getInstance().locSanPham(
                txtTimKiem.getText(), (String) cboDanhMuc.getSelectedItem()
        );
        if (danhSach.isEmpty()) {
            luoiSanPham.setLayout(new FlowLayout(FlowLayout.CENTER));
            luoiSanPham.add(new JLabel("Không tìm thấy sản phẩm phù hợp."));
        } else {
            luoiSanPham.setLayout(new GridLayout(0, 4, 14, 14));
            for (SanPham sp : danhSach) {
                luoiSanPham.add(taoTheSanPham(sp));
            }
        }
        luoiSanPham.revalidate();
        luoiSanPham.repaint();
    }

    private JPanel taoTheSanPham(SanPham sp) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblAnh = new JLabel("", SwingConstants.CENTER);
        lblAnh.setAlignmentX(CENTER_ALIGNMENT);
        lblAnh.setPreferredSize(new Dimension(160, 140));
        lblAnh.setMaximumSize(new Dimension(180, 140));
        lblAnh.setIcon(taiAnhThuNho(sp.getDuongDanAnh(), 150, 130));
        card.add(lblAnh);
        card.add(Box.createVerticalStrut(8));

        JLabel lblTen = new JLabel(sp.getTenSp());
        lblTen.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblTen.setAlignmentX(CENTER_ALIGNMENT);
        card.add(lblTen);

        JLabel lblGia = new JLabel(sp.getGiaDinhDang());
        lblGia.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblGia.setForeground(new Color(180, 30, 30));
        lblGia.setAlignmentX(CENTER_ALIGNMENT);
        card.add(lblGia);

        JLabel lblKho = new JLabel("Kho: " + sp.getTonKho() + " | " + sp.getDanhMuc());
        lblKho.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblKho.setForeground(Color.GRAY);
        lblKho.setAlignmentX(CENTER_ALIGNMENT);
        card.add(lblKho);
        card.add(Box.createVerticalStrut(8));

        JButton btnThem = new JButton("Thêm vào giỏ");
        btnThem.setAlignmentX(CENTER_ALIGNMENT);
        btnThem.setEnabled(sp.getTonKho() > 0);
        btnThem.addActionListener(e -> {
            boolean thanhCong = HeThongQuanLy.getInstance().getGioHang().themSanPham(sp, 1);
            if (thanhCong) {
                if (khiGioHangThayDoi != null) {
                    khiGioHangThayDoi.run();
                }
                JOptionPane.showMessageDialog(this, "Đã thêm \"" + sp.getTenSp() + "\" vào giỏ hàng!");
            } else {
                JOptionPane.showMessageDialog(this, "Không đủ số lượng tồn kho!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            }
        });
        card.add(btnThem);

        return card;
    }

    private ImageIcon taiAnhThuNho(String tenFile, int w, int h) {
        String[] ungVien = {
            "image/" + tenFile,
            "DoAn_Java_NangCao/image/" + tenFile,
            "SHOPQUANAO/image/" + tenFile,
            "../image/" + tenFile
        };
        for (String duongDan : ungVien) {
            File f = new File(duongDan);
            if (f.exists() && f.isFile()) {
                ImageIcon iconGoc = new ImageIcon(f.getAbsolutePath());
                Image anhThuNho = iconGoc.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                return new ImageIcon(anhThuNho);
            }
        }
        return new ImageIcon();
    }
}