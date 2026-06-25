package com.Student_Report.Student_Report.reports.domain;


import lombok.Data;

@Data
public class LeavingCertificateRequestTO {
    private Long studentId;
    private String lcNo;
    private String grNo;
    private String isDuplicate; // "DUPLICATE" or ""
}