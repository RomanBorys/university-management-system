package university_management_system.dto;

import jakarta.validation.constraints.NotNull;
import university_management_system.enums.Grade;

public class GradeRequest {

    @NotNull
    private Grade grade;

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}