package university_management_system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import university_management_system.entity.Student;
import university_management_system.repository.StudentRepository;
import university_management_system.dto.StudentRequest;
import university_management_system.dto.StudentResponse;
import university_management_system.entity.Enrollment;
import university_management_system.enums.Grade;
import university_management_system.dto.TranscriptResponse;
import university_management_system.repository.EnrollmentRepository;
import university_management_system.dto.EnrollmentResponse;
import university_management_system.enums.StudentStatus;
import university_management_system.dto.TopStudentResponse;
import university_management_system.exception.ResourceNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentResponse createStudent(StudentRequest request) {

        Student student = Student.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .enrollmentYear(request.getEnrollmentYear())
                .status(request.getStatus())
                .build();

        Student savedStudent = studentRepository.save(student);

        return new StudentResponse(
                savedStudent.getId(),
                savedStudent.getFirstName(),
                savedStudent.getLastName(),
                savedStudent.getEmail(),
                savedStudent.getEnrollmentYear(),
                savedStudent.getStatus()
        );
    }

    public List<StudentResponse> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName(),
                        student.getEmail(),
                        student.getEnrollmentYear(),
                        student.getStatus()
                ))
                .toList();
    }

    public StudentResponse getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getEnrollmentYear(),
                student.getStatus()
        );
    }

    public StudentResponse updateStudent(Long id, StudentRequest request) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setEnrollmentYear(request.getEnrollmentYear());
        student.setStatus(request.getStatus());

        Student updatedStudent = studentRepository.save(student);

        return new StudentResponse(
                updatedStudent.getId(),
                updatedStudent.getFirstName(),
                updatedStudent.getLastName(),
                updatedStudent.getEmail(),
                updatedStudent.getEnrollmentYear(),
                updatedStudent.getStatus()
        );
    }

    public void deleteStudent(Long id) {

        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found");
        }

        studentRepository.deleteById(id);
    }

    private final EnrollmentRepository enrollmentRepository;

    private double gradeToPoints(Grade grade) {

        return switch (grade) {
            case A -> 4.0;
            case B -> 3.0;
            case C -> 2.0;
            case D -> 1.0;
            case F -> 0.0;
            case NA -> 0.0;
        };
    }

    public TranscriptResponse getTranscript(Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        List<Enrollment> enrollments =
                enrollmentRepository.findByStudent(student);

        List<EnrollmentResponse> enrollmentResponses =
                enrollments.stream()
                        .map(e -> new EnrollmentResponse(
                                e.getId(),
                                student.getId(),
                                student.getFirstName() + " " + student.getLastName(),
                                e.getCourse().getId(),
                                e.getCourse().getName(),
                                e.getSemester(),
                                e.getYear(),
                                e.getGrade(),
                                e.getPaid()
                        ))
                        .toList();

        double gpa = enrollments.stream()
                .filter(e -> e.getGrade() != Grade.NA)
                .mapToDouble(e -> gradeToPoints(e.getGrade()))
                .average()
                .orElse(0.0);

        return new TranscriptResponse(
                student.getId(),
                student.getFirstName() + " " + student.getLastName(),
                gpa,
                enrollmentResponses
        );
    }

    public List<StudentResponse> getStudentsByStatus(
            StudentStatus status) {

        return studentRepository.findByStatus(status)
                .stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName(),
                        student.getEmail(),
                        student.getEnrollmentYear(),
                        student.getStatus()
                ))
                .toList();
    }

    public List<StudentResponse> getStudentsByYear(
            Integer year) {

        return studentRepository.findByEnrollmentYear(year)
                .stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName(),
                        student.getEmail(),
                        student.getEnrollmentYear(),
                        student.getStatus()
                ))
                .toList();
    }

    public List<StudentResponse> searchStudents(String keyword) {

        List<Student> students =
                studentRepository.findByFirstNameContainingIgnoreCase(keyword);

        if (students.isEmpty()) {
            students = studentRepository.findByLastNameContainingIgnoreCase(keyword);
        }

        if (students.isEmpty()) {
            students = studentRepository.findByEmailContainingIgnoreCase(keyword);
        }

        return students.stream()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName(),
                        student.getEmail(),
                        student.getEnrollmentYear(),
                        student.getStatus()
                ))
                .toList();
    }

    public List<StudentResponse> getStudentsWithUnpaidCourses() {

        List<Enrollment> enrollments =
                enrollmentRepository.findByPaidFalse();

        return enrollments.stream()
                .map(Enrollment::getStudent)
                .distinct()
                .map(student -> new StudentResponse(
                        student.getId(),
                        student.getFirstName(),
                        student.getLastName(),
                        student.getEmail(),
                        student.getEnrollmentYear(),
                        student.getStatus()
                ))
                .toList();
    }

    public List<TopStudentResponse> getTopStudents(int limit) {

        return studentRepository.findAll()
                .stream()
                .map(student -> {

                    List<Enrollment> enrollments =
                            enrollmentRepository.findByStudent(student);

                    double gpa = enrollments.stream()
                            .filter(e -> e.getGrade() != Grade.NA)
                            .mapToDouble(e -> gradeToPoints(e.getGrade()))
                            .average()
                            .orElse(0.0);

                    return new TopStudentResponse(
                            student.getId(),
                            student.getFirstName() + " " + student.getLastName(),
                            gpa
                    );
                })
                .sorted((a, b) -> Double.compare(b.getGpa(), a.getGpa()))
                .limit(limit)
                .toList();
    }
}