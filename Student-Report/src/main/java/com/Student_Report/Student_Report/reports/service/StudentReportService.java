package com.Student_Report.Student_Report.reports.service;


import jakarta.servlet.http.HttpServletResponse;

public interface StudentReportService {
    void generateStudentReport(HttpServletResponse response) throws Exception;
}