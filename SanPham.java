package model;

import java.text.NumberFormat;
import java.util.Locale;

public class SanPham {
    private String maSp;
    private String tenSp;
    private String danhMuc;
    private double giaBan;
    private int tonKho;
    private String duongDanAnh;
    private String moTa;

    public SanPham(String maSp, String tenSp, String danhMuc, double giaBan, int tonKho, String duongDanAnh, String moTa) {
        this.maSp = maSp;
        this.tenSp = tenSp;
        this.danhMuc = danhMuc;
        this.giaBan = giaBan;
        this.tonKho = tonKho;
        this.duongDanAnh = duongDanAnh;
        this.moTa = moTa;
    }

    public String getMaSp() {
        return maSp;
    }

    public String getTenSp() {
        return tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public String getDanhMuc() {
        return danhMuc;
    }

    public void setDanhMuc(String danhMuc) {
        this.danhMuc = danhMuc;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = Math.max(0, giaBan);
    }

    public int getTonKho() {
        return tonKho;
    }

    public void setTonKho(int tonKho) {
        this.tonKho = Math.max(0, tonKho);
    }

    public String getDuongDanAnh() {
        return duongDanAnh;
    }

    public void setDuongDanAnh(String duongDanAnh) {
        this.duongDanAnh = duongDanAnh;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getGiaDinhDang() {
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        return nf.format(giaBan) + " đ";
    }
}