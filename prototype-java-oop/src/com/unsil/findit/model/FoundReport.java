package com.unsil.findit.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FoundReport extends Report {
    private String storageLocation;
    private final List<Claim> claims = new ArrayList<>(); // aggregation: claims terkait report

    public FoundReport(String id, Member reporter, String itemName, String category,
                       String description, String location, LocalDate eventDate,
                       String imagePath, String storageLocation) {
        super(id, reporter, itemName, category, description, location, eventDate, imagePath);
        this.storageLocation = storageLocation;
    }

    public String getStorageLocation() { return storageLocation; }

    public void addClaim(Claim claim) {
        claims.add(claim);
    }

    public List<Claim> getClaims() {
        return Collections.unmodifiableList(claims);
    }

    @Override
    public String getReportType() {
        return "FOUND";
    }

    @Override
    public String getSummary() {
        return "[FOUND] " + getItemName() + " (" + getCategory() + ") di " + getLocation() + ", status=" + getStatus();
    }
}
