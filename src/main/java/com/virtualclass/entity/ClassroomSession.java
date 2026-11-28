package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="classroom_sessions")
@Getter @Setter
public class ClassroomSession {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="classroom_id", nullable=false) private Classroom classroom;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean active;
}
