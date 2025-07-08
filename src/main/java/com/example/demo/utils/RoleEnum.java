package com.example.demo.utils;

public enum RoleEnum {
    KHACH_HANG(0, "KhachHang"),
    QUAN_TRI(1, "QuanTri"),
    KE_TOAN(2, "KeToan"),
    DUYET_LENH(3, "DuyetLenh"),
    THUONG_VU(4, "ThuongVu"),
    DIEU_DO(5, "DieuDo"),
    XE_NANG(6, "XeNang"),
    VANG_LAI(7, "VangLai");

    private final int id;
    private final String name;

    RoleEnum(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}
