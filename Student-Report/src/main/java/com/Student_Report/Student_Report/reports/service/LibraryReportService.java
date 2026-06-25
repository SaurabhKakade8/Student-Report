package com.Student_Report.Student_Report.reports.service;



import jakarta.servlet.http.HttpServletResponse;

public interface LibraryReportService {
    void generateLibraryReport(HttpServletResponse response) throws Exception;
}