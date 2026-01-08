package com.nimblix.SchoolPEPProject.ServiceImpl;

import com.nimblix.SchoolPEPProject.Response.AssignmentPerformanceResponse;
import com.nimblix.SchoolPEPProject.Service.AssignmentPerformanceService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AssignmentPerformanceServiceImpl implements AssignmentPerformanceService {

    @Override
    public AssignmentPerformanceResponse getAssignmentPerformance(Long studentId, String term) {

        Map<String, Double> subjectWise = new HashMap<>();
        subjectWise.put("Maths", 80.0);
        subjectWise.put("Science", 75.0);
        subjectWise.put("English", 90.0);

        double overall = subjectWise.values()
            .stream()
            .mapToDouble(Double::doubleValue)
            .average()
            .orElse(0.0);

        return new AssignmentPerformanceResponse(
            studentId,
            term,
            overall,
            subjectWise
        );
    }
}
