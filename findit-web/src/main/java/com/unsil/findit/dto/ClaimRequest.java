package com.unsil.findit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ClaimRequest {
    @NotNull(message = "Laporan ditemukan wajib dipilih")
    private Long foundReportId;

    @NotBlank(message = "Bukti kepemilikan wajib diisi")
    private String proofDescription;

    public Long getFoundReportId() { return foundReportId; }
    public void setFoundReportId(Long foundReportId) { this.foundReportId = foundReportId; }
    public String getProofDescription() { return proofDescription; }
    public void setProofDescription(String proofDescription) { this.proofDescription = proofDescription; }
}
