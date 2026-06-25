package com.Student_Report.Student_Report;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties
public class StudentReportApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentReportApplication.class, args);
	}

}
