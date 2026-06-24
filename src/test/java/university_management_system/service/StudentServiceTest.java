package university_management_system.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import university_management_system.dto.StudentRequest;
import university_management_system.dto.StudentResponse;
import university_management_system.entity.Student;
import university_management_system.enums.StudentStatus;
import university_management_system.repository.StudentRepository;
import java.util.List;
import java.util.Optional;

import university_management_system.exception.ResourceNotFoundException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudent_ShouldReturnStudentResponse() {

        StudentRequest request = new StudentRequest();
        request.setFirstName("Roman");
        request.setLastName("Borys");
        request.setEmail("roman@test.com");
        request.setEnrollmentYear(2024);
        request.setStatus(StudentStatus.ACTIVE);

        Student student = Student.builder()
                .id(1L)
                .firstName("Roman")
                .lastName("Borys")
                .email("roman@test.com")
                .enrollmentYear(2024)
                .status(StudentStatus.ACTIVE)
                .build();

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        StudentResponse response =
                studentService.createStudent(request);

        assertNotNull(response);
        assertEquals("Roman", response.getFirstName());
        assertEquals("Borys", response.getLastName());

        verify(studentRepository, times(1))
                .save(any(Student.class));
    }

    @Test
    void getStudentById_ShouldReturnStudent() {

        Student student = Student.builder()
                .id(1L)
                .firstName("Roman")
                .lastName("Borys")
                .email("roman@test.com")
                .enrollmentYear(2024)
                .status(StudentStatus.ACTIVE)
                .build();

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        StudentResponse response =
                studentService.getStudentById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Roman", response.getFirstName());
    }

    @Test
    void getStudentById_ShouldThrowException() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> studentService.getStudentById(1L)
        );
    }

    @Test
    void getAllStudents_ShouldReturnList() {

        Student student = Student.builder()
                .id(1L)
                .firstName("Roman")
                .lastName("Borys")
                .email("roman@test.com")
                .enrollmentYear(2024)
                .status(StudentStatus.ACTIVE)
                .build();

        when(studentRepository.findAll())
                .thenReturn(List.of(student));

        List<StudentResponse> result =
                studentService.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Roman", result.get(0).getFirstName());
    }

    @Test
    void deleteStudent_ShouldDeleteStudent() {

        when(studentRepository.existsById(1L))
                .thenReturn(true);

        studentService.deleteStudent(1L);

        verify(studentRepository, times(1))
                .deleteById(1L);
    }

    @Test
    void deleteStudent_ShouldThrowException() {

        when(studentRepository.existsById(1L))
                .thenReturn(false);

        assertThrows(
                ResourceNotFoundException.class,
                () -> studentService.deleteStudent(1L)
        );
    }
}