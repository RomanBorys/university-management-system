package university_management_system.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import university_management_system.dto.TeacherRequest;
import university_management_system.dto.TeacherResponse;
import university_management_system.entity.Teacher;
import university_management_system.repository.TeacherRepository;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TeacherServiceTest {

    @Mock
    private TeacherRepository teacherRepository;

    @InjectMocks
    private TeacherService teacherService;

    @Test
    void createTeacher_ShouldReturnTeacherResponse() {

        TeacherRequest request = new TeacherRequest();
        request.setFirstName("John");
        request.setLastName("Smith");
        request.setEmail("john@test.com");
        request.setDateOfBirth(LocalDate.of(1980,1,1));

        Teacher teacher = new Teacher();
        teacher.setId(1L);
        teacher.setFirstName("John");
        teacher.setLastName("Smith");
        teacher.setEmail("john@test.com");

        when(teacherRepository.save(any(Teacher.class)))
                .thenReturn(teacher);

        TeacherResponse response =
                teacherService.createTeacher(request);

        assertNotNull(response);
        assertEquals("John", response.getFirstName());
    }

    @Test
    void getTeacherById_ShouldReturnTeacher() {

        Teacher teacher = new Teacher();
        teacher.setId(1L);
        teacher.setFirstName("John");

        when(teacherRepository.findById(1L))
                .thenReturn(Optional.of(teacher));

        TeacherResponse response =
                teacherService.getTeacherById(1L);

        assertEquals(1L, response.getId());
    }

    @Test
    void deleteTeacher_ShouldDeleteTeacher() {

        when(teacherRepository.existsById(1L))
                .thenReturn(true);

        teacherService.deleteTeacher(1L);

        verify(teacherRepository)
                .deleteById(1L);
    }
}