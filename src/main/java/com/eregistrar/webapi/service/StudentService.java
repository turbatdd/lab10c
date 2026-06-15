package com.eregistrar.webapi.service;

import com.eregistrar.webapi.dto.StudentRequestDTO;
import com.eregistrar.webapi.dto.StudentResponseDTO;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    List<StudentResponseDTO> getAllStudents();

    Optional<StudentResponseDTO> getStudentById(Long id);

    StudentResponseDTO registerStudent(StudentRequestDTO request);

    Optional<StudentResponseDTO> updateStudent(Long id, StudentRequestDTO request);

    boolean deleteStudent(Long id);
}
