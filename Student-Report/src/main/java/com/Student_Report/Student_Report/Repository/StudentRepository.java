package com.Student_Report.Student_Report.Repository;


import com.Student_Report.Student_Report.Dto.StudentRequestDTO;
import com.Student_Report.Student_Report.Dto.StudentResponseDTO;
import com.Student_Report.Student_Report.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}