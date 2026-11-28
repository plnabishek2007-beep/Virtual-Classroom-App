package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MaterialRepository extends JpaRepository<Material,Long> {
 List<Material> findByClassroom(Classroom classroom);
}
