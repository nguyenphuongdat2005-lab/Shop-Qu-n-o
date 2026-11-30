package model;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class GioHang {
    private final List<MucDonHang> danhSachMuc = new ArrayList<>();

    public boolean themSanPham(SanPham sanPham, int soLuong) {
        if (sanPham == null || soLuong <= 0 || sanPham.getTonKho() < soLuong) {
            return false;
        }
        for (MucDonHang muc : danhSachMuc) {
            if (muc.getSanPham().getMaSp().equals(sanPham.getMaSp())) {
                if (muc.getSoLuong() + soLuong > sanPham.getTonKho()) {
                    return false;
                }
                muc.tangSoLuong(soLuong);
                return true;
            }
        }
        danhSachMuc.add(new MucDonHang(sanPham, soLuong));
        return true;
    }

    public boolean capNhatSoLuong(String maSp, int soLuongMoi) {
        Iterator<MucDonHang> it = danhSachMuc.iterator();
        while (it.hasNext()) {
            MucDonHang muc = it.next();
            if (muc.getSanPham().getMaSp().equals(maSp)) {
                if (soLuongMoi <= 0) {
                    it.remove();
                    return true;
                }
                if (soLuongMoi > muc.getSanPham().getTonKho()) {
                    return false;
                }
                muc.setSoLuong(soLuongMoi);
                return true;
            }
        }
        return false;
    }

    public void xoaSanPham(String maSp) {
        danhSachMuc.removeIf(muc -> muc.getSanPham().getMaSp().equals(maSp));
    }

    public void lamTrong() {
        danhSachMuc.clear();
    }

    public List<MucDonHang> getDanhSachMuc() {
        return danhSachMuc;
    }

    public boolean rong() {
        return danhSachMuc.isEmpty();
    }

    public int getTongSoLuong() {
        int tong = 0;
        for (MucDonHang muc : danhSachMuc) {
            tong += muc.getSoLuong();
        }
        return tong;
    }

    public double getTongTien() {
        double tong = 0;
        for (MucDonHang muc : danhSachMuc) {
            tong += muc.getThanhTien();
        }
        return tong;
    }

    public String getTongTienDinhDang() {
        NumberFormat nf = NumberFormat.getInstance(Locale.of("vi", "VN"));
        return nf.format(getTongTien()) + " đ";
    }
}