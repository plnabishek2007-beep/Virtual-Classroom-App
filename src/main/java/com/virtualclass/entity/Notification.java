package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="notifications")
@Getter @Setter
public class Notification {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id", nullable=false) private User user;
    private String title;
    @Column(length=2000) private String message;
    private String notificationType;
    private boolean readStatus = false;
    private LocalDateTime createdAt = LocalDateTime.now();
}
