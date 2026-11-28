package com.virtualclass.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="classrooms")
@Getter @Setter
public class Classroom {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    @Column(length=2000) private String description;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="teacher_id", nullable=false) private User teacher;
    private String subject;
    private String courseCode;
    @Column(unique=true) private String joinCode;
    private Integer maximumStudents = 100;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @Enumerated(EnumType.STRING) private ClassroomStatus status = ClassroomStatus.SCHEDULED;
    private String meetingUrl;
    private LocalDateTime createdAt = LocalDateTime.now();
}
