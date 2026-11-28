package com.virtualclass.repository;
import com.virtualclass.entity.Classroom;
import com.virtualclass.entity.ClassroomStatus;
import com.virtualclass.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface ClassroomRepository extends JpaRepository<Classroom,Long> {
 List<Classroom> findByTeacher(User teacher);
 Optional<Classroom> findByJoinCode(String joinCode);
 long countByStatus(ClassroomStatus status);
}
