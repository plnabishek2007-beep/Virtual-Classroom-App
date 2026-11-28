package com.virtualclass.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="classroom_students",
 uniqueConstraints=@UniqueConstraint(columnNames={"classroom_id","student_id"}))
@Getter @Setter
public class Enrollment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="classroom_id", nullable=false) private Classroom classroom;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="student_id", nullable=false) private User student;
    private LocalDateTime enrolledAt = LocalDateTime.now();
    private Double attendancePercentage = 0.0;
}
