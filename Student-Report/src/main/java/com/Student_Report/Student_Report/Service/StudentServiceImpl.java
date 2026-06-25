package com.Student_Report.Student_Report.Service;

import com.Student_Report.Student_Report.Dto.StudentRequestDTO;
import com.Student_Report.Student_Report.Dto.StudentResponseDTO;
import com.Student_Report.Student_Report.Repository.StudentRepository;
import com.Student_Report.Student_Report.entity.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public StudentResponseDTO addStudent(StudentRequestDTO request) {
        Student student = mapToEntity(request);
        return mapToDTO(studentRepository.save(student));
    }



    @Override
    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        return mapToDTO(student);
    }

    @Override
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        student.setRollNumber(request.getRollNumber());
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDepartment(request.getDepartment());
        student.setCourse(request.getCourse());
        student.setYear(request.getYear());
        student.setContactNumber(request.getContactNumber());
        student.setAddress(request.getAddress());
        student.setGender(request.getGender());
        student.setAge(request.getAge());
        student.setBloodGroup(request.getBloodGroup());
        student.setLibraryCardNumber(request.getLibraryCardNumber());
        student.setTotalFees(request.getTotalFees());
        student.setPaidFees(request.getPaidFees());
        student.setPendingFees(request.getPendingFees());

        return mapToDTO(studentRepository.save(student));
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        studentRepository.delete(student);
    }

    private StudentResponseDTO mapToDTO(Student student) {
        return StudentResponseDTO.builder()
                .id(student.getStudentId())
                .rollNumber(student.getRollNumber())
                .name(student.getName())
                .email(student.getEmail())
                .department(student.getDepartment())
                .course(student.getCourse())
                .year(student.getYear())
                .contactNumber(student.getContactNumber())
                .address(student.getAddress())
                .gender(student.getGender())
                .age(student.getAge())
                .bloodGroup(student.getBloodGroup())
                .libraryCardNumber(student.getLibraryCardNumber())
                .totalFees(student.getTotalFees())
                .paidFees(student.getPaidFees())
                .pendingFees(student.getPendingFees())
                .build();
    }

    private Student mapToEntity(StudentRequestDTO dto) {
        return Student.builder()
                .rollNumber(dto.getRollNumber())
                .name(dto.getName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .course(dto.getCourse())
                .year(dto.getYear())
                .contactNumber(dto.getContactNumber())
                .address(dto.getAddress())
                .gender(dto.getGender())
                .age(dto.getAge())
                .bloodGroup(dto.getBloodGroup())
                .libraryCardNumber(dto.getLibraryCardNumber())
                .totalFees(dto.getTotalFees())
                .paidFees(dto.getPaidFees())
                .pendingFees(dto.getPendingFees())
                .build();
    }
}