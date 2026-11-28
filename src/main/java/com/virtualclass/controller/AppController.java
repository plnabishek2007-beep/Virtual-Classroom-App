package com.virtualclass.controller;

import com.virtualclass.entity.*;
import com.virtualclass.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Controller @RequiredArgsConstructor
public class AppController {
    private final UserRepository users;
    private final ClassroomRepository classrooms;
    private final EnrollmentRepository enrollments;
    private final AssignmentRepository assignments;
    private final SubmissionRepository submissions;
    private final AttendanceRepository attendance;
    private final ChatMessageRepository messages;
    private final MaterialRepository materials;
    private final RecordingRepository recordings;
    private final PollRepository polls;
    private final PollResponseRepository pollResponses;
    private final NotificationRepository notifications;
    private final WhiteboardRepository whiteboards;

    private User current(Authentication auth) { return users.findByEmail(auth.getName()).orElseThrow(); }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User u=current(auth); model.addAttribute("user",u);
        model.addAttribute("classrooms", classrooms.findAll());
        model.addAttribute("assignments", assignments.findAll());
        model.addAttribute("notifications", notifications.findTop20ByUserOrderByCreatedAtDesc(u));
        model.addAttribute("unread", notifications.countByUserAndReadStatusFalse(u));
        model.addAttribute("studentCount",users.countByRole(Role.STUDENT));
        model.addAttribute("teacherCount",users.countByRole(Role.TEACHER));
        model.addAttribute("submissionCount",submissions.count());
        model.addAttribute("attendanceCount",attendance.count());
        model.addAttribute("activeCount",classrooms.countByStatus(ClassroomStatus.ONGOING));
        if(u.getRole()==Role.ADMIN) return "dashboard/admin";
        if(u.getRole()==Role.TEACHER) return "dashboard/teacher";
        model.addAttribute("enrollments",enrollments.findByStudent(u));
        model.addAttribute("studentSubmissions",submissions.findByStudent(u));
        model.addAttribute("studentAttendance",attendance.findByStudent(u));
        return "dashboard/student";
    }

    @GetMapping("/classrooms")
    public String classrooms(Authentication auth,Model model) {
        User u=current(auth); model.addAttribute("user",u);
        model.addAttribute("classrooms",u.getRole()==Role.TEACHER?classrooms.findByTeacher(u):classrooms.findAll());
        return "classrooms/list";
    }
    @GetMapping("/classrooms/new")
    public String newClassroom(Authentication auth,Model model) {
        model.addAttribute("classroom",new Classroom()); model.addAttribute("user",current(auth)); return "classrooms/form";
    }
    @PostMapping("/classrooms")
    public String createClassroom(@ModelAttribute Classroom classroom,Authentication auth) {
        classroom.setTeacher(current(auth));
        if(classroom.getJoinCode()==null||classroom.getJoinCode().isBlank()) classroom.setJoinCode("VC"+UUID.randomUUID().toString().substring(0,8).toUpperCase());
        classrooms.save(classroom); return "redirect:/classrooms";
    }
    @PostMapping("/classrooms/{id}/delete")
    public String deleteClassroom(@PathVariable Long id,Authentication auth) {
        Classroom c=classrooms.findById(id).orElseThrow();
        if(current(auth).getRole()!=Role.ADMIN && c.getTeacher().getId()!=current(auth).getId()) return "redirect:/403";
        classrooms.delete(c); return "redirect:/classrooms";
    }
    @GetMapping("/classrooms/{id}")
    public String classroomDetail(@PathVariable Long id,Authentication auth,Model model) {
        Classroom c=classrooms.findById(id).orElseThrow(); User u=current(auth);
        model.addAttribute("classroom",c); model.addAttribute("user",u);
        model.addAttribute("assignments",assignments.findByClassroom(c));
        model.addAttribute("messages",messages.findTop100ByClassroomOrderBySentAtAsc(c));
        model.addAttribute("materials",materials.findByClassroom(c));
        model.addAttribute("recordings",recordings.findByClassroom(c));
        model.addAttribute("polls",polls.findByClassroom(c));
        model.addAttribute("students",enrollments.findByClassroom(c));
        return "classrooms/detail";
    }
    @PostMapping("/classrooms/join")
    public String joinClassroom(@RequestParam String joinCode,Authentication auth) {
        Classroom c=classrooms.findByJoinCode(joinCode.trim().toUpperCase()).orElseThrow();
        User u=current(auth);
        if(enrollments.findByClassroomAndStudent(c,u).isEmpty()) {
            Enrollment e=new Enrollment(); e.setClassroom(c); e.setStudent(u); enrollments.save(e);
        }
        return "redirect:/classrooms/"+c.getId();
    }

    @GetMapping("/assignments")
    public String assignmentList(Authentication auth,Model model) {
        model.addAttribute("user",current(auth)); model.addAttribute("assignments",assignments.findAll()); return "assignments/list";
    }
    @GetMapping("/assignments/new")
    public String newAssignment(Authentication auth,Model model) {
        model.addAttribute("assignment",new Assignment()); model.addAttribute("classrooms",classrooms.findAll()); model.addAttribute("user",current(auth)); return "assignments/form";
    }
    @PostMapping("/assignments")
    public String createAssignment(@ModelAttribute Assignment assignment) { assignments.save(assignment); return "redirect:/assignments"; }
    @GetMapping("/assignments/{id}")
    public String assignmentDetail(@PathVariable Long id,Authentication auth,Model model) {
        Assignment a=assignments.findById(id).orElseThrow(); model.addAttribute("assignment",a); model.addAttribute("user",current(auth));
        model.addAttribute("submissions",submissions.findByAssignment(a)); return "assignments/detail";
    }
    @PostMapping("/assignments/{id}/submit")
    public String submit(@PathVariable Long id,@RequestParam(required=false) String text,
                         @RequestParam(required=false) MultipartFile file,Authentication auth) throws IOException {
        Assignment a=assignments.findById(id).orElseThrow(); User u=current(auth);
        Submission s=submissions.findByAssignmentAndStudent(a,u).orElse(new Submission());
        s.setAssignment(a); s.setStudent(u); s.setTextSubmission(text); s.setStatus(LocalDateTime.now().isAfter(a.getDueDate())?"LATE":"SUBMITTED");
        if(file!=null&&!file.isEmpty()) s.setFileUrl(storeFile(file,"submissions"));
        submissions.save(s); return "redirect:/assignments/"+id;
    }
    @PostMapping("/assignments/submissions/{id}/grade")
    public String grade(@PathVariable Long id,@RequestParam Integer grade,@RequestParam String feedback) {
        Submission s=submissions.findById(id).orElseThrow();
        if(grade<0||grade>s.getAssignment().getTotalPoints()) throw new IllegalArgumentException("Marks must be within 0 and "+s.getAssignment().getTotalPoints());
        s.setGrade(grade); s.setFeedback(feedback); s.setStatus("GRADED"); submissions.save(s); return "redirect:/assignments/"+s.getAssignment().getId();
    }

    @GetMapping("/attendance")
    public String attendance(Authentication auth,Model model) {
        model.addAttribute("user",current(auth)); model.addAttribute("classrooms",classrooms.findAll()); model.addAttribute("records",attendance.findAll()); return "attendance/list";
    }
    @GetMapping("/chat")
    public String chat(Authentication auth,Model model) { model.addAttribute("user",current(auth)); model.addAttribute("classrooms",classrooms.findAll()); return "chat/list"; }
    @GetMapping("/live")
    public String live(Authentication auth,Model model) { model.addAttribute("user",current(auth)); model.addAttribute("classrooms",classrooms.findAll()); return "live/list"; }
    @GetMapping("/live/{id}")
    public String liveRoom(@PathVariable Long id,Authentication auth,Model model) {
        model.addAttribute("classroom",classrooms.findById(id).orElseThrow()); model.addAttribute("user",current(auth)); return "live/room";
    }
    @GetMapping("/whiteboard")
    public String whiteboard(Authentication auth,Model model) { model.addAttribute("user",current(auth)); model.addAttribute("classrooms",classrooms.findAll()); return "whiteboard/list"; }
    @GetMapping("/whiteboard/{id}")
    public String whiteboardRoom(@PathVariable Long id,Authentication auth,Model model) {
        Classroom c=classrooms.findById(id).orElseThrow(); model.addAttribute("classroom",c); model.addAttribute("user",current(auth));
        model.addAttribute("board",whiteboards.findByClassroom(c).orElse(null)); return "whiteboard/board";
    }
    @GetMapping("/calendar") public String calendar(Authentication auth,Model model){model.addAttribute("user",current(auth));model.addAttribute("classrooms",classrooms.findAll());model.addAttribute("assignments",assignments.findAll());return "calendar/list";}
    @GetMapping("/notifications") public String notifications(Authentication auth,Model model){User u=current(auth);model.addAttribute("user",u);model.addAttribute("notifications",notifications.findTop20ByUserOrderByCreatedAtDesc(u));return "notifications/list";}
    @GetMapping("/analytics") public String analytics(Authentication auth,Model model){model.addAttribute("user",current(auth));model.addAttribute("classrooms",classrooms.findAll());model.addAttribute("attendanceCount",attendance.count());model.addAttribute("submissionCount",submissions.count());return "analytics/list";}
    @GetMapping("/polls") public String polls(Authentication auth,Model model){model.addAttribute("user",current(auth));model.addAttribute("polls",polls.findAll());return "polls/list";}
    @GetMapping("/recordings") public String recordings(Authentication auth,Model model){model.addAttribute("user",current(auth));model.addAttribute("recordings",recordings.findAll());return "recordings/list";}
    @GetMapping("/materials") public String materials(Authentication auth,Model model){model.addAttribute("user",current(auth));model.addAttribute("materials",materials.findAll());return "materials/list";}
    @GetMapping("/profile") public String profile(Authentication auth,Model model){model.addAttribute("user",current(auth));return "profile/list";}

    @PostMapping("/materials/upload")
    public String uploadMaterial(@RequestParam Long classroomId,@RequestParam String title,@RequestParam MultipartFile file,Authentication auth) throws IOException {
        Material m=new Material(); m.setClassroom(classrooms.findById(classroomId).orElseThrow()); m.setUploadedBy(current(auth)); m.setTitle(title); m.setFileUrl(storeFile(file,"materials")); materials.save(m); return "redirect:/materials";
    }
    private String storeFile(MultipartFile file,String folder) throws IOException {
        String original=Path.of(file.getOriginalFilename()==null?"upload":file.getOriginalFilename()).getFileName().toString();
        String safe=UUID.randomUUID()+"_"+original.replaceAll("[^a-zA-Z0-9._-]","_");
        Path dir=Paths.get(System.getProperty("user.dir"),"uploads",folder); Files.createDirectories(dir);
        Files.copy(file.getInputStream(),dir.resolve(safe),StandardCopyOption.REPLACE_EXISTING); return "/uploads/"+folder+"/"+safe;
    }
}
