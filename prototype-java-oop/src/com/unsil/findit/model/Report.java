package com.unsil.findit.model;

import com.unsil.findit.exception.ValidationException;
import java.time.LocalDate;

public abstract class Report {
    private final String id;
    private final Member reporter;
    private String itemName;
    private String category;
    private String description;
    private String location;
    private LocalDate eventDate;
    private String imagePath;
    private ReportStatus status;

    protected Report(String id, Member reporter, String itemName, String category,
                     String description, String location, LocalDate eventDate, String imagePath) {
        this.id = id;
        this.reporter = reporter;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.location = location;
        this.eventDate = eventDate;
        this.imagePath = imagePath;
        this.status = ReportStatus.OPEN;
        validate();
    }

    public void validate() {
        if (reporter == null) throw new ValidationException("Reporter wajib diisi");
        requireText(itemName, "Nama barang");
        requireText(category, "Kategori");
        requireText(description, "Deskripsi");
        requireText(location, "Lokasi");
        if (eventDate == null) throw new ValidationException("Tanggal kejadian wajib diisi");
    }

    private void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(field + " wajib diisi");
        }
    }

    public String getId() { return id; }
    public Member getReporter() { return reporter; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public LocalDate getEventDate() { return eventDate; }
    public String getImagePath() { return imagePath; }
    public ReportStatus getStatus() { return status; }

    public void setStatus(ReportStatus status) {
        if (status == null) throw new ValidationException("Status tidak boleh null");
        this.status = status;
    }

    public abstract String getReportType();

    public abstract String getSummary();
}
