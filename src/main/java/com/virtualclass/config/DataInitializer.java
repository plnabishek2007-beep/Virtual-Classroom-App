package com.virtualclass.config;

import com.virtualclass.entity.*;
import com.virtualclass.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.UUID;

@Component @RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final UserRepository users;
    private final ClassroomRepository classrooms;
    private final EnrollmentRepository enrollments;
    private final AssignmentRepository assignments;
    private final ChatMessageRepository messages;
    private final NotificationRepository notifications;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        if (users.count() > 0) return;
        User admin = user("Admin User", "admin@virtualclass.test", "Admin123!", Role.ADMIN);
        User teacher = user("Dr. Maya Sharma", "teacher@virtualclass.test", "Teacher123!", Role.TEACHER);
        teacher.setDepartment("Computer Science");
        users.save(teacher);
        User student = user("Aarav Kumar", "student@virtualclass.test", "Student123!", Role.STUDENT);
        student.setStudentId("STU-001"); student.setDepartment("Computer Science"); student.setYear("3");
        users.save(student);
        for (int i=2;i<=10;i++) {
            User u=user("Demo Student "+i,"student"+i+"@virtualclass.test","Student123!",Role.STUDENT);
            u.setStudentId("STU-"+String.format("%03d",i)); u.setDepartment("Computer Science"); u.setYear(String.valueOf((i%4)+1));
            users.save(u);
        }

        String[] names={"Java Spring Boot","Data Science & Machine Learning","Full Stack Web Development","Cloud Computing","Database Management Systems"};
        for (int i=0;i<names.length;i++) {
            Classroom c=new Classroom(); c.setName(names[i]); c.setDescription("Hands-on learning classroom for "+names[i]+".");
            c.setTeacher(teacher); c.setSubject(names[i]); c.setCourseCode("VC-"+(100+i)); c.setJoinCode("CLASS"+(100+i));
            c.setMaximumStudents(40); c.setStatus(i==0?ClassroomStatus.ONGOING:ClassroomStatus.SCHEDULED);
            c.setStartTime(LocalDateTime.now().plusDays(i)); c.setEndTime(LocalDateTime.now().plusMonths(4)); classrooms.save(c);
            if(i<3) {
                Enrollment e=new Enrollment(); e.setClassroom(c); e.setStudent(student); enrollments.save(e);
            }
            Assignment a=new Assignment(); a.setClassroom(c); a.setTitle("Module "+(i+1)+" Assignment");
            a.setDescription("Complete the practical exercise and submit your work.");
            a.setInstructions("Explain your approach, include screenshots or a source file, and submit before the deadline.");
            a.setDueDate(LocalDateTime.now().plusDays(7+i)); a.setTotalPoints(100); assignments.save(a);
            ChatMessage m=new ChatMessage(); m.setClassroom(c); m.setUser(teacher); m.setMessage("Welcome to "+names[i]+"! Today's resources are available in the materials section."); messages.save(m);
        }
        Notification n=new Notification(); n.setUser(student); n.setTitle("Welcome to Virtual Classroom");
        n.setMessage("Your demo account is ready. Explore your classrooms and assignments.");
        n.setNotificationType("WELCOME"); notifications.save(n);
    }

    private User user(String name,String email,String password,Role role) {
        User u=new User(); u.setName(name); u.setEmail(email); u.setPassword(encoder.encode(password)); u.setRole(role); u.setEnabled(true);
        return users.save(u);
    }
}
