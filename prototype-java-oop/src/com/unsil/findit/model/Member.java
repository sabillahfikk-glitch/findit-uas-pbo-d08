package com.unsil.findit.model;

public class Member extends User {
    private String phoneNumber;

    public Member(String id, String name, String email, String passwordHash, String phoneNumber) {
        super(id, name, email, passwordHash);
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String getRole() {
        return "MEMBER";
    }

    @Override
    public String displayDashboard() {
        return "Member Dashboard - " + getName() + " (laporan saya, klaim saya, notifikasi)";
    }
}
