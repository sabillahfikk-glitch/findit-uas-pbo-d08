package com.unsil.findit.model;

import java.time.LocalDate;

public class LostReport extends Report {
    private String lastSeenDetail;

    public LostReport(String id, Member reporter, String itemName, String category,
                      String description, String location, LocalDate eventDate,
                      String imagePath, String lastSeenDetail) {
        super(id, reporter, itemName, category, description, location, eventDate, imagePath);
        this.lastSeenDetail = lastSeenDetail;
    }

    public String getLastSeenDetail() { return lastSeenDetail; }

    @Override
    public String getReportType() {
        return "LOST";
    }

    @Override
    public String getSummary() {
        return "[LOST] " + getItemName() + " (" + getCategory() + ") di " + getLocation() + ", status=" + getStatus();
    }
}
