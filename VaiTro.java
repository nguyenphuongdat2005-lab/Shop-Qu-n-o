package model;

public enum VaiTro {
    KHACH_HANG("Khách hàng"),
    QUAN_TRI("Quản trị viên");

    private final String tenHienThi;

    VaiTro(String tenHienThi) {
        this.tenHienThi = tenHienThi;
    }

    public String getTenHienThi() {
        return tenHienThi;
    }
}