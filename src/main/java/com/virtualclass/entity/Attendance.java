package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="attendances")
@Getter @Setter
public class Attendance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="classroom_id", nullable=false) private Classroom classroom;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="student_id", nullable=false) private User student;
    private LocalDate date;
    @Enumerated(EnumType.STRING) private AttendanceStatus status;
    private LocalDateTime joinTime;
    private LocalDateTime leaveTime;
}
