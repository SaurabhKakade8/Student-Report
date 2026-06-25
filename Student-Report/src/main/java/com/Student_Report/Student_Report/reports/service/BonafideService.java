package com.Student_Report.Student_Report.reports.service;

import jakarta.servlet.http.HttpServletResponse;

public interface BonafideService {
    void generateBonafide(Long studentId, HttpServletResponse response) throws Exception;
}

