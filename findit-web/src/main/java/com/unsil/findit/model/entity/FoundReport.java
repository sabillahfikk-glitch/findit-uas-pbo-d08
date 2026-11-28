package com.unsil.findit.model.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "found_report_details")
@DiscriminatorValue("FOUND")
@PrimaryKeyJoinColumn(name = "report_id")
public class FoundReport extends Report {

    @Column(name = "storage_location", length = 150)
    private String storageLocation;

    @OneToMany(mappedBy = "foundReport", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Claim> claims = new ArrayList<>();

    protected FoundReport() {}

    public FoundReport(Member reporter, String itemName, String category, String description,
                       String location, LocalDate eventDate, String imagePath, String storageLocation) {
        super(reporter, itemName, category, description, location, eventDate, imagePath);
        this.storageLocation = storageLocation;
    }

    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
    public List<Claim> getClaims() { return claims; }

    @Override
    public String getSummary() {
        return "[FOUND] " + getItemName() + " - " + getLocation() + " (" + getStatus() + ")";
    }
}
