package com.unsil.findit.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("MEMBER")
public class Member extends User {

    @Column(name = "phone_number", length = 30)
    private String phoneNumber;

    protected Member() {}

    public Member(String name, String email, String passwordHash, String phoneNumber) {
        super(name, email, passwordHash);
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    @Override
    public String displayDashboard() {
        return "member";
    }
}
