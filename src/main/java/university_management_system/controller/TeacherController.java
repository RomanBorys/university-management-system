package university_management_system.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import university_management_system.dto.TeacherRequest;
import university_management_system.dto.TeacherResponse;
import university_management_system.service.TeacherService;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    public List<TeacherResponse> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    @PostMapping
    public TeacherResponse createTeacher(
            @Valid @RequestBody TeacherRequest request) {

        return teacherService.createTeacher(request);
    }

    @GetMapping("/{id}")
    public TeacherResponse getTeacherById(
            @PathVariable Long id) {

        return teacherService.getTeacherById(id);
    }

    @PutMapping("/{id}")
    public TeacherResponse updateTeacher(
            @PathVariable Long id,
            @Valid @RequestBody TeacherRequest request) {

        return teacherService.updateTeacher(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteTeacher(
            @PathVariable Long id) {

        teacherService.deleteTeacher(id);
    }
}