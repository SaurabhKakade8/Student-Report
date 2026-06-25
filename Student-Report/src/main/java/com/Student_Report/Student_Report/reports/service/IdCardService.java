package com.Student_Report.Student_Report.reports.service;


import jakarta.servlet.http.HttpServletResponse;

public interface IdCardService {

    void generateIdCard(Long studentId,
                        HttpServletResponse response) throws Exception;
}