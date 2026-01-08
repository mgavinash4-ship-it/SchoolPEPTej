package com.nimblix.SchoolPEPProject.Response;

import java.util.Map;

public class sAssignmentPerformanceResponse {

    private Long studentId;
    private String term;
    private Map<String, Double> weeklyPercentage;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public Map<String, Double> getWeeklyPercentage() {
        return weeklyPercentage;
    }

    public void setWeeklyPercentage(Map<String, Double> weeklyPercentage) {
        this.weeklyPercentage = weeklyPercentage;
    }
}
