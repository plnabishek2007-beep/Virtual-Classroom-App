package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="assignments")
@Getter @Setter
public class Assignment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="classroom_id", nullable=false) private Classroom classroom;
    @Column(nullable=false) private String title;
    @Column(length=4000) private String description;
    @Column(length=4000) private String instructions;
    private LocalDateTime dueDate;
    private Integer totalPoints = 100;
    private String attachmentUrl;
    private LocalDateTime createdAt = LocalDateTime.now();
}
