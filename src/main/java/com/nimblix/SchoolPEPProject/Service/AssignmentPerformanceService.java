package com.nimblix.SchoolPEPProject.Service;

import com.nimblix.SchoolPEPProject.Response.AssignmentPerformanceResponse;

public interface AssignmentPerformanceService {

    AssignmentPerformanceResponse getAssignmentPerformance(Long studentId, String term);
}
