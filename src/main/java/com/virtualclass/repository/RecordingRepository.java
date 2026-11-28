package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RecordingRepository extends JpaRepository<Recording,Long> {
 List<Recording> findByClassroom(Classroom classroom);
}
