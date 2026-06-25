package com.Student_Report.Student_Report.reports.service;

import com.Student_Report.Student_Report.reports.domain.MigrationCertificateRequestTO;
import jakarta.servlet.http.HttpServletResponse;

public interface MigrationCertificateService {

    void generateCertificate(
            MigrationCertificateRequestTO request,
            HttpServletResponse response) throws Exception;
}
