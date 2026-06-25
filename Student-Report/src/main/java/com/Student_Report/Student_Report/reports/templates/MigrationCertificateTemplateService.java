package com.Student_Report.Student_Report.reports.templates;

import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.domain.MigrationCertificateRequestTO;

public interface MigrationCertificateTemplateService {
    String buildFo(
            Student student,
            MigrationCertificateRequestTO request
    );
}
