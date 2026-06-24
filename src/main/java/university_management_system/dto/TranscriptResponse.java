package university_management_system.dto;

import java.util.List;

public class TranscriptResponse {

    private Long studentId;
    private String studentName;

    private Double gpa;

    private List<EnrollmentResponse> enrollments;

    public TranscriptResponse() {
    }

    public TranscriptResponse(Long studentId,
                              String studentName,
                              Double gpa,
                              List<EnrollmentResponse> enrollments) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.gpa = gpa;
        this.enrollments = enrollments;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Double getGpa() {
        return gpa;
    }

    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }

    public List<EnrollmentResponse> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<EnrollmentResponse> enrollments) {
        this.enrollments = enrollments;
    }
}