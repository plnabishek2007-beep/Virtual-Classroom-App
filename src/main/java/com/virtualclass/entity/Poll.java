package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="polls")
@Getter @Setter
public class Poll {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="classroom_id", nullable=false) private Classroom classroom;
    @Column(nullable=false, length=1000) private String question;
    @Column(length=4000) private String options;
    private LocalDateTime createdAt = LocalDateTime.now();
    private boolean active = true;
}
