package com.oceanblue.grades.dto;

public class StudentPatchDTO {

    private Double average;

    private String letterGrade;

    private String status;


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