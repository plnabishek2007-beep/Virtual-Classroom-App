package com.virtualclass.repository;
import com.virtualclass.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface PollResponseRepository extends JpaRepository<PollResponse,Long> {
 Optional<PollResponse> findByPollAndUser(Poll poll, User user);
 List<PollResponse> findByPoll(Poll poll);
}
