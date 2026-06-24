package university_management_system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import university_management_system.dto.CourseRequest;
import university_management_system.dto.CourseResponse;
import university_management_system.entity.Course;
import university_management_system.entity.Teacher;
import university_management_system.repository.CourseRepository;
import university_management_system.repository.TeacherRepository;
import university_management_system.exception.ResourceNotFoundException;
import university_management_system.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public CourseResponse createCourse(CourseRequest request) {

        Teacher teacher = teacherRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found"));

        Course course = new Course();

        course.setName(request.getName());
        course.setCredits(request.getCredits());
        course.setDescription(request.getDescription());
        course.setTeacher(teacher);

        Course savedCourse = courseRepository.save(course);

        return new CourseResponse(
                savedCourse.getId(),
                savedCourse.getName(),
                savedCourse.getCredits(),
                savedCourse.getDescription(),
                teacher.getId(),
                teacher.getFirstName() + " " + teacher.getLastName()
        );
    }

    public List<CourseResponse> getAllCourses() {

        return courseRepository.findAll()
                .stream()
                .map(course -> new CourseResponse(
                        course.getId(),
                        course.getName(),
                        course.getCredits(),
                        course.getDescription(),
                        course.getTeacher().getId(),
                        course.getTeacher().getFirstName() + " "
                                + course.getTeacher().getLastName()
                ))
                .toList();
    }

    public CourseResponse getCourseById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        return new CourseResponse(
                course.getId(),
                course.getName(),
                course.getCredits(),
                course.getDescription(),
                course.getTeacher().getId(),
                course.getTeacher().getFirstName() + " "
                        + course.getTeacher().getLastName()
        );
    }

    public CourseResponse updateCourse(
            Long id,
            CourseRequest request) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Course not found"));

        Teacher teacher = teacherRepository.findById(
                        request.getTeacherId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Teacher not found"));

        course.setName(request.getName());
        course.setCredits(request.getCredits());
        course.setDescription(request.getDescription());
        course.setTeacher(teacher);

        Course updatedCourse =
                courseRepository.save(course);

        return new CourseResponse(
                updatedCourse.getId(),
                updatedCourse.getName(),
                updatedCourse.getCredits(),
                updatedCourse.getDescription(),
                teacher.getId(),
                teacher.getFirstName() + " "
                        + teacher.getLastName()
        );
    }

    public void deleteCourse(Long id) {

        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course not found");
        }

        courseRepository.deleteById(id);
    }
}