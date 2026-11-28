package com.unsil.findit.controller;

import com.unsil.findit.service.ClaimService;
import com.unsil.findit.service.ReportService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ClaimService claimService;
    private final ReportService reportService;

    public AdminController(ClaimService claimService, ReportService reportService) {
        this.claimService = claimService;
        this.reportService = reportService;
    }

    @GetMapping("/claims")
    public String claims(Model model) {
        model.addAttribute("claims", claimService.findAllClaims());
        return "admin/claims";
    }

    @PostMapping("/claims/{id}/verify")
    public String verify(@PathVariable Long id,
                         @RequestParam boolean approved,
                         @RequestParam(required = false) String note,
                         Authentication auth) {
        claimService.verifyClaim(auth.getName(), id, approved, note);
        return "redirect:/admin/claims?verified";
    }

    @GetMapping("/reports")
    public String reports(@RequestParam(required = false) String keyword,
                          @RequestParam(required = false) String category,
                          @RequestParam(required = false) String location,
                          @RequestParam(required = false) String type,
                          Model model) {
        model.addAttribute("reports", reportService.findAll(keyword, category, location, type));
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        model.addAttribute("location", location);
        model.addAttribute("type", type);
        return "admin/reports";
    }
}