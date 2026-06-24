package university_management_system.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import university_management_system.dto.EnrollmentRequest;
import university_management_system.dto.EnrollmentResponse;
import university_management_system.service.EnrollmentService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import university_management_system.dto.GradeRequest;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping
    public EnrollmentResponse createEnrollment(
            @Valid @RequestBody EnrollmentRequest request) {

        return enrollmentService.createEnrollment(request);
    }

    @PutMapping("/{id}/grade")
    public EnrollmentResponse assignGrade(
            @PathVariable Long id,
            @Valid @RequestBody GradeRequest request) {

        return enrollmentService.assignGrade(id, request);
    }

    @PutMapping("/{id}/paid")
    public EnrollmentResponse markAsPaid(
            @PathVariable Long id) {

        return enrollmentService.markAsPaid(id);
    }
}