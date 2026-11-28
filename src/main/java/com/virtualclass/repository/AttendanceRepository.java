package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AttendanceRepository extends JpaRepository<Attendance,Long> {
 List<Attendance> findByClassroom(Classroom classroom);
 List<Attendance> findByStudent(User student);
}
