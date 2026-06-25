package com.Student_Report.Student_Report.reports.controller;


import com.Student_Report.Student_Report.reports.service.LibraryReportService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reports")
public class LibraryReportController {

    private final LibraryReportService libraryReportService;

    @GetMapping("/library-cards")
    public void generateLibraryReport(HttpServletResponse response) throws Exception {
        libraryReportService.generateLibraryReport(response);
    }
}