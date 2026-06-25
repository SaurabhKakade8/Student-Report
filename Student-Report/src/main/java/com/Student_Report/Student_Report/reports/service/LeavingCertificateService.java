package com.Student_Report.Student_Report.reports.service;




import com.Student_Report.Student_Report.reports.domain.LeavingCertificateRequestTO;
import jakarta.servlet.http.HttpServletResponse;

public interface LeavingCertificateService {
    void generateLC(LeavingCertificateRequestTO request, HttpServletResponse response) throws Exception;
}