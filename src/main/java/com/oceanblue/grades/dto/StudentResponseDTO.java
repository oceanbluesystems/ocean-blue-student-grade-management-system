package com.oceanblue.grades.dto;


public class StudentResponseDTO {

    private Long studentId;

    private String studentName;

    private Double average;

    private String letterGrade;

    private String status;


    public StudentResponseDTO() {

    }


    public StudentResponseDTO(
            Long studentId,
            String studentName,
            Double average,
            String letterGrade,
            String status
    ) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.average = average;
        this.letterGrade = letterGrade;
        this.status = status;

    }


    public Long getStudentId() {
        return studentId;
    }


    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }


    public String getStudentName() {
        return studentName;
    }


    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }


    public Double getAverage() {
        return average;
    }


    public void setAverage(Double average) {
        this.average = average;
    }


    public String getLetterGrade() {
        return letterGrade;
    }


    public void setLetterGrade(String letterGrade) {
        this.letterGrade = letterGrade;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }
}