package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="materials")
@Getter @Setter
public class Material {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="classroom_id", nullable=false) private Classroom classroom;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="uploaded_by", nullable=false) private User uploadedBy;
    @Column(nullable=false) private String title;
    private String fileUrl;
    private LocalDateTime uploadedAt = LocalDateTime.now();
}
