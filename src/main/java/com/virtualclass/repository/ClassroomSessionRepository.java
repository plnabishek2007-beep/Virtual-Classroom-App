package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClassroomSessionRepository extends JpaRepository<ClassroomSession,Long> {}
