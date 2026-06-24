package university_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import university_management_system.entity.Student;
import university_management_system.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import university_management_system.dto.StudentRequest;
import university_management_system.dto.StudentResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;
import university_management_system.dto.TranscriptResponse;
import university_management_system.enums.StudentStatus;
import org.springframework.web.bind.annotation.RequestParam;
import university_management_system.dto.TopStudentResponse;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<StudentResponse> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public StudentResponse createStudent(
            @Valid @RequestBody StudentRequest request) {

        return studentService.createStudent(request);
    }

    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentResponse updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request) {

        return studentService.updateStudent(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    @GetMapping("/{id}/transcript")
    public TranscriptResponse getTranscript(
            @PathVariable Long id) {

        return studentService.getTranscript(id);
    }

    @GetMapping("/status/{status}")
    public List<StudentResponse> getByStatus(
            @PathVariable StudentStatus status) {

        return studentService.getStudentsByStatus(status);
    }

    @GetMapping("/year/{year}")
    public List<StudentResponse> getByYear(
            @PathVariable Integer year) {

        return studentService.getStudentsByYear(year);
    }

    @GetMapping("/search")
    public List<StudentResponse> searchStudents(
            @RequestParam String keyword) {

        return studentService.searchStudents(keyword);
    }

    @GetMapping("/unpaid")
    public List<StudentResponse> getStudentsWithUnpaidCourses() {

        return studentService.getStudentsWithUnpaidCourses();
    }

    @GetMapping("/top")
    public List<TopStudentResponse> getTopStudents(
            @RequestParam(defaultValue = "5") int limit) {

        return studentService.getTopStudents(limit);
    }
}