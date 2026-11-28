package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {
 List<Enrollment> findByStudent(User student);
 List<Enrollment> findByClassroom(Classroom classroom);
 Optional<Enrollment> findByClassroomAndStudent(Classroom classroom, User student);
}
