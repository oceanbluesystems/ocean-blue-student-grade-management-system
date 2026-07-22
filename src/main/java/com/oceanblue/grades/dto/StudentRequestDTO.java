package com.oceanblue.grades.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class StudentRequestDTO {

    private int studentId;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Min(value = 0, message = "Average cannot be less than 0")
    @Max(value = 100, message = "Average cannot be greater than 100")
    private double average;

    @NotBlank(message = "Letter grade is required")
    private String letterGrade;

    @NotBlank(message = "Status is required")
    private String status;

    public StudentRequestDTO() {

    }

    public StudentRequestDTO(int studentId,
                             String firstName,
                             String lastName,
                             double average,
                             String letterGrade,
                             String status) {

        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.average = average;
        this.letterGrade = letterGrade;
        this.status = status;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double average) {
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