package com.virtualclass.controller;

import com.virtualclass.entity.*;
import com.virtualclass.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {
    private final ClassroomRepository classrooms;
    private final AssignmentRepository assignments;
    private final AttendanceRepository attendance;
    private final PollRepository polls;

    @GetMapping("/classrooms")
    public List<Classroom> allClassrooms(){ return classrooms.findAll(); }
    @GetMapping("/classrooms/{id}")
    public ResponseEntity<Classroom> classroom(@PathVariable Long id){ return classrooms.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @GetMapping("/assignments")
    public List<Assignment> allAssignments(){ return assignments.findAll(); }
    @GetMapping("/attendance/classroom/{id}")
    public List<Attendance> attendance(@PathVariable Long id){
        return classrooms.findById(id).map(attendance::findByClassroom).orElse(List.of());
    }
    @GetMapping("/health")
    public Map<String,String> health(){ return Map.of("status","UP","application","Virtual Classroom"); }
}
