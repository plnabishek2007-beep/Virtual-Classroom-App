package com.virtualclass.repository;
import com.virtualclass.entity.User;
import com.virtualclass.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User,Long> {
 Optional<User> findByEmail(String email);
 long countByRole(Role role);
}
