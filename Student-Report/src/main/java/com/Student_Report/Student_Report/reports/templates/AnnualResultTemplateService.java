package com.Student_Report.Student_Report.reports.templates;

import com.Student_Report.Student_Report.reports.domain.AnnualResultRequestTO;

public interface AnnualResultTemplateService {
    String buildFo(AnnualResultRequestTO request);
}
