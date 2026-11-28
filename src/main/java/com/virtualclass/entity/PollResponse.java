package com.virtualclass.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name="poll_responses",
 uniqueConstraints=@UniqueConstraint(columnNames={"poll_id","user_id"}))
@Getter @Setter
public class PollResponse {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="poll_id", nullable=false) private Poll poll;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id", nullable=false) private User user;
    private String selectedOption;
    private LocalDateTime respondedAt = LocalDateTime.now();
}
