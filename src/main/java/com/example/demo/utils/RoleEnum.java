package com.example.demo.utils;

public enum RoleEnum {
    KHACH_HANG(0, "KHACH_HANG"),
    QUAN_TRI(1, "ADMIN"),
    KE_TOAN(2, "KE_TOAN"),
    DUYET_LENH(3, "DUYET_LENH"),
    THUONG_VU(4, "THUONG_VU"),
    DIEU_DO(5, "DIEU_DO"),
    XE_NANG(6, "XE_NANG"),
    VANG_LAI(7, "VANG_LAI");

    private final int id;
    private final String name;

    RoleEnum(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}

