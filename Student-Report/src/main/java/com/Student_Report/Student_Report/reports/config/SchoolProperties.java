package com.Student_Report.Student_Report.reports.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "school")
public class SchoolProperties {
    private String trustName;       // MITRA SADHANA SHIKSHAN PRASARAK MANDAL
    private String name;            // LATE BHAGIRATHI YASHWANTRAO PATHRIKAR COLLEGE
    private String address;
    private String phone;
    private String email;
    private String website;
    private String logo;
    private String registrationNo;  // 2547
    private String medium;          // English
    private String board;           // Maharashtra State Board...


}