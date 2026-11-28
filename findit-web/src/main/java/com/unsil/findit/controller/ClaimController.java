package com.unsil.findit.controller;

import com.unsil.findit.dto.ClaimRequest;
import com.unsil.findit.service.ClaimService;
import com.unsil.findit.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ClaimController {

    private final ClaimService claimService;
    private final ReportService reportService;

    public ClaimController(ClaimService claimService, ReportService reportService) {
        this.claimService = claimService;
        this.reportService = reportService;
    }

    @GetMapping("/claims/new")
    public String form(@RequestParam Long foundReportId, Model model) {
        ClaimRequest req = new ClaimRequest();
        req.setFoundReportId(foundReportId);
        model.addAttribute("claimRequest", req);
        model.addAttribute("report", reportService.findById(foundReportId));
        return "claims/form";
    }

    @PostMapping("/claims")
    public String submit(@Valid @ModelAttribute("claimRequest") ClaimRequest request,
                         BindingResult bindingResult,
                         Authentication auth, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("report", reportService.findById(request.getFoundReportId()));
            return "claims/form";
        }
        claimService.submitClaim(auth.getName(), request.getFoundReportId(), request.getProofDescription());
        return "redirect:/reports/" + request.getFoundReportId() + "?claimed";
    }

    @GetMapping("/claims/my")
    public String myClaims(Authentication auth, Model model) {
        model.addAttribute("claims", claimService.findMyClaims(auth.getName()));
        return "claims/my";
    }
}
