package university_management_system.dto;

public class TopStudentResponse {

    private Long studentId;
    private String studentName;
    private Double gpa;

    public TopStudentResponse() {
    }

    public TopStudentResponse(Long studentId,
                              String studentName,
                              Double gpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.gpa = gpa;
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
}