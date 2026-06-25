package com.Student_Report.Student_Report.Service;




import com.Student_Report.Student_Report.Dto.StudentRequestDTO;
import com.Student_Report.Student_Report.Dto.StudentResponseDTO;

import java.util.List;

public interface StudentService {
    StudentResponseDTO addStudent(StudentRequestDTO request);
    StudentResponseDTO getStudentById(Long id);
    List<StudentResponseDTO> getAllStudents();
    StudentResponseDTO updateStudent(Long id, StudentRequestDTO request);
    void deleteStudent(Long id);
}