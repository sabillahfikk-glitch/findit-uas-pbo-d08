package com.unsil.findit.model;

public class Admin extends User {
    private String staffCode;

    public Admin(String id, String name, String email, String passwordHash, String staffCode) {
        super(id, name, email, passwordHash);
        this.staffCode = staffCode;
    }

    public String getStaffCode() {
        return staffCode;
    }

    public void setStaffCode(String staffCode) {
        this.staffCode = staffCode;
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    @Override
    public String displayDashboard() {
        return "Admin Dashboard - " + getName() + " (verifikasi klaim, kelola laporan, statistik)";
    }
}
