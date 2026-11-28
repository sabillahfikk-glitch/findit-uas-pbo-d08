package com.unsil.findit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ReportRequest {
    @NotBlank(message = "Nama barang wajib diisi")
    private String itemName;

    @NotBlank(message = "Kategori wajib diisi")
    private String category;

    @NotBlank(message = "Deskripsi wajib diisi")
    private String description;

    @NotBlank(message = "Lokasi wajib diisi")
    private String location;

    @NotNull(message = "Tanggal kejadian wajib diisi")
    private LocalDate eventDate;

    private String lastSeenDetail; // lost
    private String storageLocation; // found

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }
    public String getLastSeenDetail() { return lastSeenDetail; }
    public void setLastSeenDetail(String lastSeenDetail) { this.lastSeenDetail = lastSeenDetail; }
    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
}
