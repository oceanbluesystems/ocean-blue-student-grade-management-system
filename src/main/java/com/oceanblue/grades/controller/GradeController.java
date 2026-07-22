package com.oceanblue.grades.controller;


import java.util.List;


import com.oceanblue.grades.service.GradeService;
import com.oceanblue.grades.dto.StudentRequestDTO;
import com.oceanblue.grades.dto.StudentResponseDTO;
import com.oceanblue.grades.dto.StudentPatchDTO;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/students")
public class GradeController {


    private final GradeService gradeService;


    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }



    // ==========================================
    // CREATE - POST
    // ==========================================
    @PostMapping
    public ResponseEntity<StudentResponseDTO> saveStudent(
            @Valid @RequestBody StudentRequestDTO dto) {


        StudentResponseDTO savedStudent =
                gradeService.saveStudent(dto);


        return ResponseEntity
                .status(201)
                .body(savedStudent);

    }



    // ==========================================
    // READ ALL - GET
    // ==========================================
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {


        List<StudentResponseDTO> students =
                gradeService.getAllStudents();


        return ResponseEntity.ok(students);

    }



    // ==========================================
    // READ ONE - GET
    // ==========================================
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(
            @PathVariable int id) {


        StudentResponseDTO student =
                gradeService.getStudentById(id);


        return ResponseEntity.ok(student);

    }



    // ==========================================
    // UPDATE FULL RECORD - PUT
    // ==========================================
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable int id,
            @Valid @RequestBody StudentRequestDTO dto) {


        StudentResponseDTO updatedStudent =
                gradeService.updateStudent(id, dto);


        return ResponseEntity.ok(updatedStudent);

    }



    // ==========================================
    // UPDATE PARTIAL RECORD - PATCH
    // ==========================================
    @PatchMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> patchStudent(
            @PathVariable int id,
            @RequestBody StudentPatchDTO dto) {


        StudentResponseDTO updatedStudent =
                gradeService.patchStudent(id, dto);


        return ResponseEntity.ok(updatedStudent);

    }



    // ==========================================
    // DELETE
    // ==========================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable int id) {


        gradeService.deleteStudent(id);


        return ResponseEntity
                .noContent()
                .build();

    }

}