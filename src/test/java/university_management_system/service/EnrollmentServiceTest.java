package university_management_system.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import university_management_system.dto.EnrollmentRequest;
import university_management_system.dto.EnrollmentResponse;
import university_management_system.dto.GradeRequest;
import university_management_system.entity.Course;
import university_management_system.entity.Enrollment;
import university_management_system.entity.Student;
import university_management_system.enums.Grade;
import university_management_system.repository.CourseRepository;
import university_management_system.repository.EnrollmentRepository;
import university_management_system.repository.StudentRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private EnrollmentService enrollmentService;

    @Test
    void createEnrollment_ShouldReturnEnrollmentResponse() {

        Student student = new Student();
        student.setId(1L);
        student.setFirstName("Roman");
        student.setLastName("Borys");

        Course course = new Course();
        course.setId(1L);
        course.setName("Java");

        EnrollmentRequest request = new EnrollmentRequest();
        request.setStudentId(1L);
        request.setCourseId(1L);
        request.setSemester("Fall");
        request.setYear(2025);

        Enrollment enrollment = new Enrollment();
        enrollment.setId(1L);
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setSemester("Fall");
        enrollment.setYear(2025);
        enrollment.setGrade(Grade.NA);
        enrollment.setPaid(false);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(course));

        when(enrollmentRepository.save(any(Enrollment.class)))
                .thenReturn(enrollment);

        EnrollmentResponse response =
                enrollmentService.createEnrollment(request);

        assertNotNull(response);
        assertEquals(Grade.NA, response.getGrade());
    }

    @Test
    void assignGrade_ShouldUpdateGrade() {

        Student student = new Student();
        student.setId(1L);

        Course course = new Course();
        course.setId(1L);
        course.setName("Java");

        Enrollment enrollment = new Enrollment();
        enrollment.setId(1L);
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setGrade(Grade.A);

        GradeRequest request = new GradeRequest();
        request.setGrade(Grade.A);

        when(enrollmentRepository.findById(1L))
                .thenReturn(Optional.of(enrollment));

        when(enrollmentRepository.save(any()))
                .thenReturn(enrollment);

        EnrollmentResponse response =
                enrollmentService.assignGrade(1L, request);

        assertEquals(Grade.A, response.getGrade());
    }

    @Test
    void markAsPaid_ShouldSetPaidTrue() {

        Enrollment enrollment = new Enrollment();
        enrollment.setId(1L);
        enrollment.setPaid(true);

        Student student = new Student();
        student.setId(1L);

        Course course = new Course();
        course.setId(1L);
        course.setName("Java");

        enrollment.setStudent(student);
        enrollment.setCourse(course);

        when(enrollmentRepository.findById(1L))
                .thenReturn(Optional.of(enrollment));

        when(enrollmentRepository.save(any()))
                .thenReturn(enrollment);

        EnrollmentResponse response =
                enrollmentService.markAsPaid(1L);

        assertTrue(response.getPaid());
    }
}