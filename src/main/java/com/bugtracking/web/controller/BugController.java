
package com.bugtracking.web.controller;

import com.bugtracking.web.model.Bug;
import com.bugtracking.web.service.BugService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@Controller
public class BugController {

    private final BugService bugService;

    public BugController(BugService bugService) {
        this.bugService = bugService;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String severity,
            @RequestParam(required = false) String status,
            Model model) {

        // Get all bugs for dashboard charts
        List<Bug> allBugs = bugService.getAllBugs();

        // Count bugs by status
        Map<String, Long> statusCounts = allBugs.stream()
                .collect(Collectors.groupingBy(
                        bug -> bug.getStatus() == null || bug.getStatus().isBlank()
                                ? "Unspecified" : bug.getStatus(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ));

        // Count bugs by severity
        Map<String, Long> severityCounts = allBugs.stream()
                .collect(Collectors.groupingBy(
                        bug -> bug.getSeverity() == null || bug.getSeverity().isBlank()
                                ? "Unspecified" : bug.getSeverity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ));

        model.addAttribute("statusCounts", statusCounts);
        model.addAttribute("severityCounts", severityCounts);

        // Search and filter bugs
        if ((severity != null && !severity.isBlank()) ||
            (status != null && !status.isBlank())) {

            model.addAttribute("bugs",
                    bugService.filterBugs(
                            severity == null || severity.isBlank() ? null : severity,
                            status == null || status.isBlank() ? null : status
                    ));

        } else if (keyword != null && !keyword.isBlank()) {

            model.addAttribute("bugs",
                    bugService.searchBugs(keyword.trim()));

        } else {
            model.addAttribute("bugs", allBugs);
        }

        // Existing dashboard information
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedSeverity", severity);
        model.addAttribute("selectedStatus", status);

        model.addAttribute("totalBugs", bugService.getTotalBugs());
        model.addAttribute("openBugs", bugService.getOpenBugs());
        model.addAttribute("inProgressBugs", bugService.getInProgressBugs());
        model.addAttribute("resolvedBugs", bugService.getResolvedBugs());

        return "index";
    }

    @PostMapping("/bugs/add")
    public String addBug(@ModelAttribute Bug bug) {
        bugService.addBug(bug);
        return "redirect:/";
    }

    @GetMapping("/bugs/delete/{id}")
    public String deleteBug(@PathVariable Integer id) {
        bugService.deleteBug(id);
        return "redirect:/";
    }

    @GetMapping("/bugs/edit/{id}")
    public String editBug(@PathVariable Integer id, Model model) {
        Bug bug = bugService.getBugById(id);
        model.addAttribute("bug", bug);
        return "edit";
    }

    @GetMapping("/bugs/details/{id}")
    public String viewBugDetails(@PathVariable Integer id, Model model) {
        Bug bug = bugService.getBugById(id);
        model.addAttribute("bug", bug);
        return "details";
    }

    @PostMapping("/bugs/update")
    public String updateBug(@ModelAttribute Bug bug) {
        bugService.updateBug(bug);
        return "redirect:/";
    }

    @GetMapping("/bugs/export/csv")
    public void exportBugsToCSV(HttpServletResponse response) throws IOException {

        response.setContentType("text/csv");
        response.setCharacterEncoding("UTF-8");
        response.setHeader(
            "Content-Disposition",
            "attachment; filename=bug-report.csv"
        );

        List<Bug> bugs = bugService.getAllBugs();

        PrintWriter writer = response.getWriter();

        writer.println("ID,Title,Description,Severity,Status,Assignee");

        for (Bug bug : bugs) {
            writer.println(
                bug.getId() + "," +
                csvValue(bug.getTitle()) + "," +
                csvValue(bug.getDescription()) + "," +
                csvValue(bug.getSeverity()) + "," +
                csvValue(bug.getStatus()) + "," +
                csvValue(bug.getAssignee())
            );
        }

        writer.flush();
    }

    private String csvValue(String value) {
        if (value == null) {
            return "\"\"";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

}