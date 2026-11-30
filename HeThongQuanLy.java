package manager;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import model.DonHang;
import model.GioHang;
import model.MucDonHang;
import model.SanPham;
import model.TaiKhoan;
import model.VaiTro;

public class HeThongQuanLy {
    private static HeThongQuanLy instance;

    private final Map<String, TaiKhoan> danhSachTaiKhoan = new LinkedHashMap<>();
    private final List<SanPham> danhSachSanPham = new ArrayList<>();
    private final List<DonHang> danhSachDonHang = new ArrayList<>();
    private final GioHang gioHang = new GioHang();
    private final AtomicInteger boDemDonHang = new AtomicInteger(1001);
    private final AtomicInteger boDemSanPham = new AtomicInteger(21);

    private TaiKhoan taiKhoanHienTai;

    private HeThongQuanLy() {
        khoiTaoTaiKhoanMau();
        khoiTaoSanPhamMau();
        khoiTaoLichSuDonHangCu();
    }

    public static synchronized HeThongQuanLy getInstance() {
        if (instance == null) {
            instance = new HeThongQuanLy();
        }
        return instance;
    }

    private void khoiTaoTaiKhoanMau() {
       
        TaiKhoan khach2 = new TaiKhoan(
                "dat", "192005", "Nguyễn Phương Đạt", "0707877173",
                "Quận 11, TP. Hồ Chí Minh", VaiTro.KHACH_HANG
        );
        TaiKhoan quanTri = new TaiKhoan(
                "admin", "123", "Quản Trị Viên Cửa Hàng", "0707877173",
                "Văn phòng điều hành HCM", VaiTro.QUAN_TRI
        );
        
        danhSachTaiKhoan.put(khach2.getTenDangNhap(), khach2);
        danhSachTaiKhoan.put(quanTri.getTenDangNhap(), quanTri);
    }

    private void khoiTaoSanPhamMau() {
        danhSachSanPham.add(new SanPham("SP01", "Áo Khoác Bomber Nam", "Áo Khoác", 480000, 15, "boomber.jpg", "Bomber vải dù chống gió nhẹ, form trẻ trung."));
        danhSachSanPham.add(new SanPham("SP02", "Quần Kaki Ống Đứng", "Quần", 360000, 20, "kaki.jpg", "Kaki cotton co giãn nhẹ, đứng form, dễ phối đồ."));
        danhSachSanPham.add(new SanPham("SP03", "Giày Sneaker Classic", "Giày & Phụ Kiện", 690000, 12, "sneaker_classic.jpg", "Sneaker cổ điển đế êm, phù hợp đi học và đi làm."));
        danhSachSanPham.add(new SanPham("SP04", "Quần Jean Denim", "Quần", 450000, 18, "denim.jpg", "Denim dày dặn, màu xanh washed hiện đại."));
        danhSachSanPham.add(new SanPham("SP05", "Quần Cargo Túi Hộp", "Quần", 420000, 14, "cargo.jpg", "Quần túi hộp phong cách streetwear năng động."));
        danhSachSanPham.add(new SanPham("SP06", "Giày Sneaker Basic", "Giày & Phụ Kiện", 550000, 16, "sneaker_baisic.jpg", "Sneaker tối giản màu trung tính, nhẹ chân cả ngày."));
        danhSachSanPham.add(new SanPham("SP07", "Áo Cardigan Dệt Kim", "Áo Khoác", 390000, 10, "cardigan.jpg", "Cardigan len mỏng thoáng khí, mặc khoác ngoài đẹp."));
        danhSachSanPham.add(new SanPham("SP08", "Túi Đeo Chéo Thời Trang", "Giày & Phụ Kiện", 240000, 25, "tui.jpg", "Túi đeo chéo gọn nhẹ, nhiều ngăn tiện dụng."));
        danhSachSanPham.add(new SanPham("SP09", "Áo Polo Pique", "Áo Thun & Polo", 290000, 22, "polo.jpg", "Áo polo cá sấu thoáng mát, thấm hút mồ hôi tốt."));
        danhSachSanPham.add(new SanPham("SP10", "Áo Sơ Mi Classic", "Áo Sơ Mi", 330000, 18, "classic.jpg", "Sơ mi phom classic lịch sự, ít nhăn."));
        danhSachSanPham.add(new SanPham("SP11", "Áo Thun Over Size", "Áo Thun & Polo", 210000, 30, "over_size.jpg", "Áo thun form rộng thoải mái, chất cotton mềm mịn."));
        danhSachSanPham.add(new SanPham("SP12", "Áo Hoodie Nỉ Bông", "Áo Khoác", 440000, 15, "hoodie.jpg", "Hoodie nỉ giữ ấm tốt, mũ hai lớp dày dặn."));
        danhSachSanPham.add(new SanPham("SP13", "Nón Lưỡi Trai", "Giày & Phụ Kiện", 150000, 28, "non.jpg", "Nón lưỡi trai khóa sau tùy chỉnh kích cỡ."));
        danhSachSanPham.add(new SanPham("SP14", "Áo Sơ Mi Form Suông", "Áo Sơ Mi", 340000, 14, "suong.jpg", "Sơ mi suông phóng khoáng, mặc đi chơi hoặc công sở."));
        danhSachSanPham.add(new SanPham("SP15", "Áo Sơ Mi Oxford", "Áo Sơ Mi", 370000, 16, "oxford.jpg", "Vải oxford đặc trưng, bền đẹp và sang trọng."));
        danhSachSanPham.add(new SanPham("SP16", "Áo Khoác Thời Trang", "Áo Khoác", 520000, 11, "khoac.jpg", "Áo khoác thiết kế hiện đại, dễ kết hợp trang phục."));
        danhSachSanPham.add(new SanPham("SP17", "Áo Linen Thoáng Mát", "Áo Sơ Mi", 350000, 17, "Linen.jpg", "Chất liệu linen tự nhiên mát mẻ, phù hợp khí hậu nóng."));
        danhSachSanPham.add(new SanPham("SP18", "Áo Thun Slim Fit", "Áo Thun & Polo", 220000, 24, "slim_fit.jpg", "Áo thun ôm nhẹ tôn dáng, co giãn 4 chiều."));
        danhSachSanPham.add(new SanPham("SP19", "Balo Laptop & Du Lịch", "Giày & Phụ Kiện", 490000, 13, "balo.jpg", "Balo chống nước nhẹ, ngăn laptop chống sốc."));
        danhSachSanPham.add(new SanPham("SP20", "Combo Phụ Kiện Mix", "Giày & Phụ Kiện", 270000, 19, "images (1).jpg", "Mẫu sản phẩm thời trang bổ sung trong bộ sưu tập."));
    }

    private void khoiTaoLichSuDonHangCu() {
        SanPham sp1 = timSanPhamTheoMa("SP01");
        SanPham sp2 = timSanPhamTheoMa("SP09");
        SanPham sp3 = timSanPhamTheoMa("SP03");
        SanPham sp4 = timSanPhamTheoMa("SP11");

        if (sp1 != null && sp2 != null) {
            List<MucDonHang> donCu1 = new ArrayList<>();
            donCu1.add(new MucDonHang(sp1, 1));
            donCu1.add(new MucDonHang(sp2, 2));
            danhSachDonHang.add(new DonHang(
                    "DH0901", "khach", "Nguyễn Minh Khoa", "0908123456",
                    "TP. Hồ Chí Minh", donCu1, 1060000, "Đã giao", "15/10/2026 14:20"
            ));
        }

        if (sp3 != null && sp4 != null) {
            List<MucDonHang> donCu2 = new ArrayList<>();
            donCu2.add(new MucDonHang(sp3, 1));
            donCu2.add(new MucDonHang(sp4, 1));
            danhSachDonHang.add(new DonHang(
                    "DH0915", "khach", "Nguyễn Minh Khoa", "0908123456",
                    "TP. Hồ Chí Minh", donCu2, 900000, "Đã giao", "02/11/2026 19:05"
            ));
        }

        if (sp4 != null) {
            List<MucDonHang> donCu3 = new ArrayList<>();
            donCu3.add(new MucDonHang(sp4, 2));
            danhSachDonHang.add(new DonHang(
                    "DH0920", "lananh", "Trần Lan Anh", "0912345678",
                    "Quận 3, TP. Hồ Chí Minh", donCu3, 420000, "Đã hủy", "10/11/2026 09:45"
            ));
        }
    }

    public SanPham timSanPhamTheoMa(String maSp) {
        for (SanPham sp : danhSachSanPham) {
            if (sp.getMaSp().equalsIgnoreCase(maSp)) {
                return sp;
            }
        }
        return null;
    }

    public boolean dangKy(String tenDangNhap, String matKhau, String hoTen, String soDienThoai, String diaChi) {
        if (tenDangNhap == null || tenDangNhap.isBlank() || matKhau == null || matKhau.isBlank()) {
            return false;
        }
        String key = tenDangNhap.trim();
        if (danhSachTaiKhoan.containsKey(key)) {
            return false;
        }
        danhSachTaiKhoan.put(key, new TaiKhoan(
                key, matKhau,
                hoTen == null ? "" : hoTen.trim(),
                soDienThoai == null ? "" : soDienThoai.trim(),
                diaChi == null ? "" : diaChi.trim(),
                VaiTro.KHACH_HANG
        ));
        return true;
    }

    public boolean dangNhap(String tenDangNhap, String matKhau) {
        if (tenDangNhap == null || matKhau == null) {
            return false;
        }
        TaiKhoan tk = danhSachTaiKhoan.get(tenDangNhap.trim());
        if (tk != null && tk.getMatKhau().equals(matKhau)) {
            taiKhoanHienTai = tk;
            gioHang.lamTrong();
            return true;
        }
        return false;
    }

    public void dangXuat() {
        taiKhoanHienTai = null;
        gioHang.lamTrong();
    }

    public TaiKhoan getTaiKhoanHienTai() {
        return taiKhoanHienTai;
    }

    public boolean laQuanTri() {
        return taiKhoanHienTai != null && taiKhoanHienTai.getVaiTro() == VaiTro.QUAN_TRI;
    }

    public List<SanPham> getDanhSachSanPham() {
        return danhSachSanPham;
    }

    public SanPham themSanPham(String tenSp, String danhMuc, double giaBan, int tonKho, String duongDanAnh, String moTa) {
        if (tenSp == null || tenSp.isBlank() || giaBan < 0 || tonKho < 0) {
            return null;
        }
        String maSp = String.format(Locale.of("vi", "VN"), "SP%02d", boDemSanPham.getAndIncrement());
        String anh = (duongDanAnh == null || duongDanAnh.isBlank()) ? "images (1).jpg" : duongDanAnh.trim();
        String dm = (danhMuc == null || danhMuc.isBlank()) ? "Áo Thun & Polo" : danhMuc.trim();
        String mt = (moTa == null || moTa.isBlank()) ? "Sản phẩm thời trang mới cập nhật." : moTa.trim();
        SanPham sp = new SanPham(maSp, tenSp.trim(), dm, giaBan, tonKho, anh, mt);
        danhSachSanPham.add(sp);
        return sp;
    }

    public boolean capNhatSanPham(String maSp, String tenSp, String danhMuc, double giaBan, int tonKho, String duongDanAnh) {
        SanPham sp = timSanPhamTheoMa(maSp);
        if (sp == null || tenSp == null || tenSp.isBlank() || giaBan < 0 || tonKho < 0) {
            return false;
        }
        sp.setTenSp(tenSp.trim());
        if (danhMuc != null && !danhMuc.isBlank()) {
            sp.setDanhMuc(danhMuc.trim());
        }
        sp.setGiaBan(giaBan);
        sp.setTonKho(tonKho);
        if (duongDanAnh != null && !duongDanAnh.isBlank()) {
            sp.setDuongDanAnh(duongDanAnh.trim());
        }
        return true;
    }

    public boolean xoaSanPham(String maSp) {
        return danhSachSanPham.removeIf(sp -> sp.getMaSp().equalsIgnoreCase(maSp));
    }

    public List<String> getDanhMuc() {
        List<String> ds = new ArrayList<>();
        ds.add("Tất cả");
        for (SanPham sp : danhSachSanPham) {
            if (!ds.contains(sp.getDanhMuc())) {
                ds.add(sp.getDanhMuc());
            }
        }
        return ds;
    }

    public List<SanPham> locSanPham(String tuKhoa, String danhMuc) {
        String key = tuKhoa == null ? "" : tuKhoa.trim().toLowerCase();
        List<SanPham> ketQua = new ArrayList<>();
        for (SanPham sp : danhSachSanPham) {
            boolean hopDanhMuc = danhMuc == null || "Tất cả".equals(danhMuc) || sp.getDanhMuc().equals(danhMuc);
            boolean hopTuKhoa = key.isEmpty()
                    || sp.getTenSp().toLowerCase().contains(key)
                    || sp.getMaSp().toLowerCase().contains(key)
                    || sp.getDanhMuc().toLowerCase().contains(key);
            if (hopDanhMuc && hopTuKhoa) {
                ketQua.add(sp);
            }
        }
        return ketQua;
    }

    public GioHang getGioHang() {
        return gioHang;
    }

    public DonHang datHang(String tenNguoiNhan, String soDienThoai, String diaChiGiao) {
        if (taiKhoanHienTai == null || gioHang.rong()) {
            return null;
        }
        for (MucDonHang muc : gioHang.getDanhSachMuc()) {
            if (muc.getSoLuong() > muc.getSanPham().getTonKho()) {
                return null;
            }
        }
        for (MucDonHang muc : gioHang.getDanhSachMuc()) {
            SanPham sp = muc.getSanPham();
            sp.setTonKho(sp.getTonKho() - muc.getSoLuong());
        }
        String maDon = "DH" + boDemDonHang.getAndIncrement();
        DonHang donHang = new DonHang(
                maDon,
                taiKhoanHienTai.getTenDangNhap(),
                tenNguoiNhan,
                soDienThoai,
                diaChiGiao,
                gioHang.getDanhSachMuc(),
                gioHang.getTongTien()
        );
        danhSachDonHang.add(0, donHang);
        gioHang.lamTrong();
        return donHang;
    }

    public List<DonHang> getDonHangCuaTaiKhoanHienTai() {
        if (taiKhoanHienTai == null) {
            return new ArrayList<>();
        }
        List<DonHang> ketQua = new ArrayList<>();
        for (DonHang dh : danhSachDonHang) {
            if (dh.getTenDangNhap().equals(taiKhoanHienTai.getTenDangNhap())) {
                ketQua.add(dh);
            }
        }
        return ketQua;
    }

    public List<DonHang> getTatCaDonHang() {
        return danhSachDonHang;
    }

    public boolean capNhatTrangThaiDonHang(String maDon, String trangThaiMoi) {
        for (DonHang dh : danhSachDonHang) {
            if (dh.getMaDon().equals(maDon)) {
                if ("Đã hủy".equals(dh.getTrangThai()) && !"Đã hủy".equals(trangThaiMoi)) {
                    return false;
                }
                if ("Đã hủy".equals(trangThaiMoi) && !"Đã hủy".equals(dh.getTrangThai())) {
                    for (MucDonHang muc : dh.getDanhSachSanPham()) {
                        SanPham sp = muc.getSanPham();
                        sp.setTonKho(sp.getTonKho() + muc.getSoLuong());
                    }
                }
                dh.setTrangThai(trangThaiMoi);
                return true;
            }
        }
        return false;
    }

    public boolean huyDonHang(String maDon) {
        for (DonHang dh : danhSachDonHang) {
            if (dh.getMaDon().equals(maDon) && "Đã xác nhận".equals(dh.getTrangThai())) {
                for (MucDonHang muc : dh.getDanhSachSanPham()) {
                    SanPham sp = muc.getSanPham();
                    sp.setTonKho(sp.getTonKho() + muc.getSoLuong());
                }
                dh.setTrangThai("Đã hủy");
                return true;
            }
        }
        return false;
    }
}