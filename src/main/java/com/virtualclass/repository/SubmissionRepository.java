package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface SubmissionRepository extends JpaRepository<Submission,Long> {
 Optional<Submission> findByAssignmentAndStudent(Assignment assignment, User student);
 List<Submission> findByStudent(User student);
 List<Submission> findByAssignment(Assignment assignment);
}
