package university_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import university_management_system.entity.Student;
import university_management_system.enums.StudentStatus;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByStatus(StudentStatus status);

    List<Student> findByEnrollmentYear(Integer enrollmentYear);

    List<Student> findByFirstNameContainingIgnoreCase(String firstName);

    List<Student> findByLastNameContainingIgnoreCase(String lastName);

    List<Student> findByEmailContainingIgnoreCase(String email);
}