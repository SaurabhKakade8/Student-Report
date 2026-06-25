package com.Student_Report.Student_Report.Dto;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {
    private Long id;
    private String rollNumber;
    private String name;
    private String email;
    private String department;
    private String course;
    private Integer year;
    private String contactNumber;
    private String address;
    private String gender;
    private Integer age;
    private String bloodGroup;
    private String libraryCardNumber;
    private Double totalFees;
    private Double paidFees;
    private Double pendingFees;
}