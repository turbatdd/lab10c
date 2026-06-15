package com.eregistrar.webapi.service.impl;

import com.eregistrar.webapi.domain.Student;
import com.eregistrar.webapi.dto.StudentRequestDTO;
import com.eregistrar.webapi.dto.StudentResponseDTO;
import com.eregistrar.webapi.repository.StudentRepository;
import com.eregistrar.webapi.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<StudentResponseDTO> getStudentById(Long id) {
        return studentRepository.findById(id).map(this::toResponseDTO);
    }

    @Override
    public StudentResponseDTO registerStudent(StudentRequestDTO request) {
        Student student = toEntity(request);
        return toResponseDTO(studentRepository.save(student));
    }

    @Override
    public Optional<StudentResponseDTO> updateStudent(Long id, StudentRequestDTO request) {
        return studentRepository.findById(id).map(existing -> {
            existing.setStudentNumber(request.getStudentNumber());
            existing.setFirstName(request.getFirstName());
            existing.setMiddleName(request.getMiddleName());
            existing.setLastName(request.getLastName());
            existing.setCgpa(request.getCgpa());
            existing.setEnrollmentDate(request.getEnrollmentDate());
            existing.setIsInternational(request.getIsInternational());
            return toResponseDTO(studentRepository.save(existing));
        });
    }

    @Override
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private Student toEntity(StudentRequestDTO dto) {
        Student student = new Student();
        student.setStudentNumber(dto.getStudentNumber());
        student.setFirstName(dto.getFirstName());
        student.setMiddleName(dto.getMiddleName());
        student.setLastName(dto.getLastName());
        student.setCgpa(dto.getCgpa());
        student.setEnrollmentDate(dto.getEnrollmentDate());
        student.setIsInternational(dto.getIsInternational());
        return student;
    }

    private StudentResponseDTO toResponseDTO(Student student) {
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setStudentId(student.getStudentId());
        dto.setStudentNumber(student.getStudentNumber());
        dto.setFirstName(student.getFirstName());
        dto.setMiddleName(student.getMiddleName());
        dto.setLastName(student.getLastName());
        dto.setCgpa(student.getCgpa());
        dto.setEnrollmentDate(student.getEnrollmentDate());
        dto.setIsInternational(student.getIsInternational());
        return dto;
    }
}
