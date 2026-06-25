package com.Student_Report.Student_Report.reports.templates;





import com.Student_Report.Student_Report.entity.Student;

import java.util.List;

public interface StudentReportTemplateService {
    String buildFo(List<Student> students);
}
