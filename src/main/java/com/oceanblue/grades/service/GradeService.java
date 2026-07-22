package com.oceanblue.grades.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.oceanblue.grades.dto.StudentPatchDTO;
import com.oceanblue.grades.dto.StudentRequestDTO;
import com.oceanblue.grades.dto.StudentResponseDTO;
import com.oceanblue.grades.exception.StudentNotFoundException;
import com.oceanblue.grades.model.Student;
import com.oceanblue.grades.repository.StudentRepository;


@Service
public class GradeService {


    private final StudentRepository studentRepository;


    public GradeService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }



    // ==========================================
    // CREATE - POST
    // ==========================================
    public StudentResponseDTO saveStudent(StudentRequestDTO dto) {


        Student student = new Student();


        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setAverage(dto.getAverage());
        student.setLetterGrade(dto.getLetterGrade());
        student.setStatus(dto.getStatus());


        Student savedStudent =
                studentRepository.save(student);


        return convertToResponseDTO(savedStudent);

    }




    // ==========================================
    // READ ALL - GET
    // ==========================================
    public List<StudentResponseDTO> getAllStudents() {


        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());

    }





    // ==========================================
    // READ ONE - GET
    // ==========================================
    public StudentResponseDTO getStudentById(int studentId) {


        Student student =
                studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student with ID "
                                + studentId
                                + " was not found."));


        return convertToResponseDTO(student);

    }





    // ==========================================
    // UPDATE FULL RECORD - PUT
    // ==========================================
    public StudentResponseDTO updateStudent(
            int studentId,
            StudentRequestDTO dto) {


        Student existingStudent =
                studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student with ID "
                                + studentId
                                + " was not found."));


        existingStudent.setFirstName(dto.getFirstName());
        existingStudent.setLastName(dto.getLastName());
        existingStudent.setAverage(dto.getAverage());
        existingStudent.setLetterGrade(dto.getLetterGrade());
        existingStudent.setStatus(dto.getStatus());


        Student updatedStudent =
                studentRepository.save(existingStudent);


        return convertToResponseDTO(updatedStudent);

    }





    // ==========================================
    // PATCH PARTIAL UPDATE
    // ==========================================
    public StudentResponseDTO patchStudent(
            int studentId,
            StudentPatchDTO dto) {


        Student existingStudent =
                studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student with ID "
                                + studentId
                                + " was not found."));


        if(dto.getAverage() != null) {
            existingStudent.setAverage(dto.getAverage());
        }


        if(dto.getLetterGrade() != null) {
            existingStudent.setLetterGrade(dto.getLetterGrade());
        }


        if(dto.getStatus() != null) {
            existingStudent.setStatus(dto.getStatus());
        }


        Student updatedStudent =
                studentRepository.save(existingStudent);


        return convertToResponseDTO(updatedStudent);

    }





    // ==========================================
    // DELETE
    // ==========================================
    public void deleteStudent(int studentId) {


        Student student =
                studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student with ID "
                                + studentId
                                + " was not found."));


        studentRepository.delete(student);

    }





    // ==========================================
    // ENTITY → DTO CONVERTER
    // ==========================================
    private StudentResponseDTO convertToResponseDTO(
            Student student) {


        String fullName =
                student.getFirstName()
                + " "
                + student.getLastName();


        return new StudentResponseDTO(

                (long) student.getStudentId(),
                fullName,
                student.getAverage(),
                student.getLetterGrade(),
                student.getStatus()

        );

    }

}