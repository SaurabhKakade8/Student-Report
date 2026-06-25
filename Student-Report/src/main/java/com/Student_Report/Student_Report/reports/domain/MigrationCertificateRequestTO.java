package com.Student_Report.Student_Report.reports.domain;

import lombok.Data;

@Data
public class MigrationCertificateRequestTO {

    private Long studentId;
    private String certificateNo;
    private String migrationTo;
    private String reason;
}
