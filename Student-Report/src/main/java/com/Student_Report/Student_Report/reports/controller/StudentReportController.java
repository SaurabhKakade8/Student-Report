package com.Student_Report.Student_Report.reports.controller;



import com.Student_Report.Student_Report.reports.service.StudentReportService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reports")
public class StudentReportController {

    private final StudentReportService studentReportService;

    @GetMapping("/students")
    public void generateStudentReport(HttpServletResponse response) throws Exception {
        studentReportService.generateStudentReport(response);
    }

}