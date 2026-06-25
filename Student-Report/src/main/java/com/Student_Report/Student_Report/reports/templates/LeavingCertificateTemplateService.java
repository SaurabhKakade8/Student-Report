package com.Student_Report.Student_Report.reports.templates;


import com.Student_Report.Student_Report.entity.Student;
import com.Student_Report.Student_Report.reports.domain.LeavingCertificateRequestTO;

public interface LeavingCertificateTemplateService {
    String    buildFo(Student student, LeavingCertificateRequestTO request);
}