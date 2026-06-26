package com.Student_Report.Student_Report.reports.service;



import com.Student_Report.Student_Report.reports.domain.AnnualResultRequestTO;
import jakarta.servlet.http.HttpServletResponse;

public interface AnnualResultService {
    void generateAnnualResult(AnnualResultRequestTO request, HttpServletResponse response) throws Exception;
}