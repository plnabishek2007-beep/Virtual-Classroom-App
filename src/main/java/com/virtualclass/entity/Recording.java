package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="recordings")
@Getter @Setter
public class Recording {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="classroom_id", nullable=false) private Classroom classroom;
    private String title;
    private String recordingUrl;
    private String duration;
    private LocalDateTime recordedAt = LocalDateTime.now();
    private boolean visible = true;
}
