package model;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DonHang {
    private String maDon;
    private String tenDangNhap;
    private String tenNguoiNhan;
    private String soDienThoai;
    private String diaChiGiao;
    private List<MucDonHang> danhSachSanPham;
    private double tongTien;
    private String trangThai;
    private String ngayDat;

    public DonHang(String maDon, String tenDangNhap, String tenNguoiNhan, String soDienThoai,
                   String diaChiGiao, List<MucDonHang> mucDonHang, double tongTien) {
        this(maDon, tenDangNhap, tenNguoiNhan, soDienThoai, diaChiGiao, mucDonHang, tongTien,
                "Đã xác nhận", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
    }

    public DonHang(String maDon, String tenDangNhap, String tenNguoiNhan, String soDienThoai,
                   String diaChiGiao, List<MucDonHang> mucDonHang, double tongTien,
                   String trangThai, String ngayDat) {
        this.maDon = maDon;
        this.tenDangNhap = tenDangNhap;
        this.tenNguoiNhan = tenNguoiNhan;
        this.soDienThoai = soDienThoai;
        this.diaChiGiao = diaChiGiao;
        this.danhSachSanPham = new ArrayList<>();
        if (mucDonHang != null) {
            for (MucDonHang m : mucDonHang) {
                this.danhSachSanPham.add(new MucDonHang(m.getSanPham(), m.getSoLuong(), m.getDonGia()));
            }
        }
        this.tongTien = tongTien;
        this.trangThai = trangThai;
        this.ngayDat = ngayDat;
    }

    public String getMaDon() {
        return maDon;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public String getTenNguoiNhan() {
        return tenNguoiNhan;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public String getDiaChiGiao() {
        return diaChiGiao;
    }

    public List<MucDonHang> getDanhSachSanPham() {
        return danhSachSanPham;
    }

    public double getTongTien() {
        return tongTien;
    }

    public String getTongTienDinhDang() {
        NumberFormat nf = NumberFormat.getInstance(Locale.of("vi", "VN"));
        return nf.format(tongTien) + " đ";
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getNgayDat() {
        return ngayDat;
    }
}