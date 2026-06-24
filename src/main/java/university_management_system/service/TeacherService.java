package university_management_system.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import university_management_system.dto.TeacherRequest;
import university_management_system.dto.TeacherResponse;
import university_management_system.entity.Teacher;
import university_management_system.repository.TeacherRepository;
import university_management_system.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherResponse createTeacher(TeacherRequest request) {

        Teacher teacher = new Teacher();

        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());
        teacher.setEmail(request.getEmail());
        teacher.setDateOfBirth(request.getDateOfBirth());
        teacher.setPosition(request.getPosition());

        Teacher savedTeacher = teacherRepository.save(teacher);

        return new TeacherResponse(
                savedTeacher.getId(),
                savedTeacher.getFirstName(),
                savedTeacher.getLastName(),
                savedTeacher.getEmail(),
                savedTeacher.getDateOfBirth(),
                savedTeacher.getPosition()
        );
    }

    public List<TeacherResponse> getAllTeachers() {
        return teacherRepository.findAll()
                .stream()
                .map(t -> new TeacherResponse(
                        t.getId(),
                        t.getFirstName(),
                        t.getLastName(),
                        t.getEmail(),
                        t.getDateOfBirth(),
                        t.getPosition()
                ))
                .toList();
    }

    public TeacherResponse getTeacherById(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Teacher not found"));

        return new TeacherResponse(
                teacher.getId(),
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getEmail(),
                teacher.getDateOfBirth(),
                teacher.getPosition()
        );
    }

    public TeacherResponse updateTeacher(
            Long id,
            TeacherRequest request) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Teacher not found"));

        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());
        teacher.setEmail(request.getEmail());
        teacher.setDateOfBirth(request.getDateOfBirth());
        teacher.setPosition(request.getPosition());

        Teacher updatedTeacher =
                teacherRepository.save(teacher);

        return new TeacherResponse(
                updatedTeacher.getId(),
                updatedTeacher.getFirstName(),
                updatedTeacher.getLastName(),
                updatedTeacher.getEmail(),
                updatedTeacher.getDateOfBirth(),
                updatedTeacher.getPosition()
        );
    }

    public void deleteTeacher(Long id) {

        if (!teacherRepository.existsById(id)) {
            throw new ResourceNotFoundException("Teacher not found");
        }

        teacherRepository.deleteById(id);
    }
}