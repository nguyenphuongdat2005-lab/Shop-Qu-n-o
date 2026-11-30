package model;

import java.text.NumberFormat;
import java.util.Locale;

public class MucDonHang {
    private SanPham sanPham;
    private int soLuong;
    private double donGia;

    public MucDonHang(SanPham sanPham, int soLuong) {
        this.sanPham = sanPham;
        this.soLuong = Math.max(1, soLuong);
        this.donGia = sanPham != null ? sanPham.getGiaBan() : 0;
    }

    public MucDonHang(SanPham sanPham, int soLuong, double donGia) {
        this.sanPham = sanPham;
        this.soLuong = Math.max(1, soLuong);
        this.donGia = Math.max(0, donGia);
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = Math.max(0, soLuong);
    }

    public void tangSoLuong(int them) {
        this.soLuong += Math.max(1, them);
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = Math.max(0, donGia);
    }

    public double getThanhTien() {
        return donGia * soLuong;
    }

    public String getThanhTienDinhDang() {
        NumberFormat nf = NumberFormat.getInstance(Locale.of("vi", "VN"));
        return nf.format(getThanhTien()) + " đ";
    }
}