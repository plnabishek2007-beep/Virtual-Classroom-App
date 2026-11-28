package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface WhiteboardRepository extends JpaRepository<Whiteboard,Long> {
 Optional<Whiteboard> findByClassroom(Classroom classroom);
}
