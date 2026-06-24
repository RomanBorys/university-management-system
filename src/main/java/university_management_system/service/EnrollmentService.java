package university_management_system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import university_management_system.dto.EnrollmentRequest;
import university_management_system.dto.EnrollmentResponse;
import university_management_system.entity.Course;
import university_management_system.entity.Enrollment;
import university_management_system.entity.Student;

import university_management_system.enums.Grade;

import university_management_system.repository.CourseRepository;
import university_management_system.repository.EnrollmentRepository;
import university_management_system.repository.StudentRepository;
import university_management_system.dto.GradeRequest;
import university_management_system.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentResponse createEnrollment(
            EnrollmentRequest request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Enrollment enrollment = new Enrollment();

        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setSemester(request.getSemester());
        enrollment.setYear(request.getYear());

        enrollment.setGrade(Grade.NA);
        enrollment.setPaid(false);

        Enrollment saved = enrollmentRepository.save(enrollment);

        return new EnrollmentResponse(
                saved.getId(),
                student.getId(),
                student.getFirstName() + " " + student.getLastName(),
                course.getId(),
                course.getName(),
                saved.getSemester(),
                saved.getYear(),
                saved.getGrade(),
                saved.getPaid()
        );
    }

    public EnrollmentResponse assignGrade(
            Long enrollmentId,
            GradeRequest request) {

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        enrollment.setGrade(request.getGrade());

        Enrollment saved = enrollmentRepository.save(enrollment);

        return new EnrollmentResponse(
                saved.getId(),
                saved.getStudent().getId(),
                saved.getStudent().getFirstName() + " " +
                        saved.getStudent().getLastName(),
                saved.getCourse().getId(),
                saved.getCourse().getName(),
                saved.getSemester(),
                saved.getYear(),
                saved.getGrade(),
                saved.getPaid()
        );
    }

    public EnrollmentResponse markAsPaid(Long enrollmentId) {

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        enrollment.setPaid(true);

        Enrollment saved = enrollmentRepository.save(enrollment);

        return new EnrollmentResponse(
                saved.getId(),
                saved.getStudent().getId(),
                saved.getStudent().getFirstName() + " " +
                        saved.getStudent().getLastName(),
                saved.getCourse().getId(),
                saved.getCourse().getName(),
                saved.getSemester(),
                saved.getYear(),
                saved.getGrade(),
                saved.getPaid()
        );
    }
}