package com.unsil.findit.model.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "lost_report_details")
@DiscriminatorValue("LOST")
@PrimaryKeyJoinColumn(name = "report_id")
public class LostReport extends Report {

    @Column(name = "last_seen_detail")
    private String lastSeenDetail;

    protected LostReport() {}

    public LostReport(Member reporter, String itemName, String category, String description,
                      String location, LocalDate eventDate, String imagePath, String lastSeenDetail) {
        super(reporter, itemName, category, description, location, eventDate, imagePath);
        this.lastSeenDetail = lastSeenDetail;
    }

    public String getLastSeenDetail() { return lastSeenDetail; }
    public void setLastSeenDetail(String lastSeenDetail) { this.lastSeenDetail = lastSeenDetail; }

    @Override
    public String getSummary() {
        return "[LOST] " + getItemName() + " - " + getLocation() + " (" + getStatus() + ")";
    }
}
