package com.unsil.findit.controller;

import com.unsil.findit.dto.ReportRequest;
import com.unsil.findit.model.entity.Report;
import com.unsil.findit.service.ClaimService;
import com.unsil.findit.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;
    private final ClaimService claimService;

    public ReportController(ReportService reportService, ClaimService claimService) {
        this.reportService = reportService;
        this.claimService = claimService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String category,
                       @RequestParam(required = false) String location,
                       @RequestParam(required = false) String type,
                       Model model) {
        model.addAttribute("reports", reportService.findAll(keyword, category, location, type));
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        model.addAttribute("location", location);
        model.addAttribute("type", type);
        return "reports/list";
    }

    @GetMapping("/my")
    public String myReports(Authentication auth, Model model) {
        model.addAttribute("reports", reportService.findMyReports(auth.getName()));
        return "reports/my";
    }

    @GetMapping("/lost/new")
    public String newLost(Model model) {
        model.addAttribute("reportRequest", new ReportRequest());
        model.addAttribute("mode", "lost");
        return "reports/form";
    }

    @GetMapping("/found/new")
    public String newFound(Model model) {
        model.addAttribute("reportRequest", new ReportRequest());
        model.addAttribute("mode", "found");
        return "reports/form";
    }

    @PostMapping("/lost")
    public String createLost(@Valid @ModelAttribute("reportRequest") ReportRequest request,
                             BindingResult bindingResult,
                             @RequestParam(value = "image", required = false) MultipartFile image,
                             Authentication auth, Model model) {
        if (bindingResult.hasErrors()) { model.addAttribute("mode", "lost"); return "reports/form"; }
        reportService.createLostReport(auth.getName(), request, image);
        return "redirect:/reports/my?created";
    }

    @PostMapping("/found")
    public String createFound(@Valid @ModelAttribute("reportRequest") ReportRequest request,
                              BindingResult bindingResult,
                              @RequestParam(value = "image", required = false) MultipartFile image,
                              Authentication auth, Model model) {
        if (bindingResult.hasErrors()) { model.addAttribute("mode", "found"); return "reports/form"; }
        reportService.createFoundReport(auth.getName(), request, image);
        return "redirect:/reports/my?created";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Report report = reportService.findById(id);
        model.addAttribute("report", report);
        model.addAttribute("matches", reportService.getMatchesForReport(id));
        model.addAttribute("claims", claimService.findClaimsForReport(id));
        return "reports/detail";
    }
}
