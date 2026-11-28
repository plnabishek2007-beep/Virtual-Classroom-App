package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="submissions",
 uniqueConstraints=@UniqueConstraint(columnNames={"assignment_id","student_id"}))
@Getter @Setter
public class Submission {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="assignment_id", nullable=false) private Assignment assignment;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="student_id", nullable=false) private User student;
    private String fileUrl;
    @Column(length=4000) private String textSubmission;
    private LocalDateTime submittedAt = LocalDateTime.now();
    private Integer grade;
    @Column(length=4000) private String feedback;
    private String status = "SUBMITTED";
}
