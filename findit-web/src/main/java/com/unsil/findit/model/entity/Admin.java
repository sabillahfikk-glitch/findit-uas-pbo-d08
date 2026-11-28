package com.unsil.findit.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    @Column(name = "staff_code", length = 30)
    private String staffCode;

    protected Admin() {}

    public Admin(String name, String email, String passwordHash, String staffCode) {
        super(name, email, passwordHash);
        this.staffCode = staffCode;
    }

    public String getStaffCode() { return staffCode; }
    public void setStaffCode(String staffCode) { this.staffCode = staffCode; }

    @Override
    public String displayDashboard() {
        return "admin";
    }
}
