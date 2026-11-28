package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="whiteboards")
@Getter @Setter
public class Whiteboard {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="classroom_id", nullable=false) private Classroom classroom;
    @Column(columnDefinition="TEXT") private String data;
    private LocalDateTime updatedAt = LocalDateTime.now();
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="updated_by") private User updatedBy;
}
