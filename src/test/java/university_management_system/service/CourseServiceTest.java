package university_management_system.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import university_management_system.dto.CourseRequest;
import university_management_system.dto.CourseResponse;
import university_management_system.entity.Course;
import university_management_system.entity.Teacher;
import university_management_system.repository.CourseRepository;
import university_management_system.repository.TeacherRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private TeacherRepository teacherRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void createCourse_ShouldReturnCourseResponse() {

        Teacher teacher = new Teacher();
        teacher.setId(1L);
        teacher.setFirstName("John");
        teacher.setLastName("Smith");

        CourseRequest request = new CourseRequest();
        request.setName("Java");
        request.setCredits(5);
        request.setDescription("Java Course");
        request.setTeacherId(1L);

        Course course = new Course();
        course.setId(1L);
        course.setName("Java");
        course.setCredits(5);
        course.setDescription("Java Course");
        course.setTeacher(teacher);

        when(teacherRepository.findById(1L))
                .thenReturn(Optional.of(teacher));

        when(courseRepository.save(any(Course.class)))
                .thenReturn(course);

        CourseResponse response = courseService.createCourse(request);

        assertNotNull(response);
        assertEquals("Java", response.getName());

        verify(courseRepository, times(1))
                .save(any(Course.class));
    }

    @Test
    void getCourseById_ShouldReturnCourse() {

        Teacher teacher = new Teacher();
        teacher.setId(1L);
        teacher.setFirstName("John");
        teacher.setLastName("Smith");

        Course course = new Course();
        course.setId(1L);
        course.setName("Java");
        course.setTeacher(teacher);

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(course));

        CourseResponse response =
                courseService.getCourseById(1L);

        assertEquals(1L, response.getId());
        assertEquals("Java", response.getName());
    }

    @Test
    void deleteCourse_ShouldDeleteCourse() {

        when(courseRepository.existsById(1L))
                .thenReturn(true);

        courseService.deleteCourse(1L);

        verify(courseRepository, times(1))
                .deleteById(1L);
    }
}