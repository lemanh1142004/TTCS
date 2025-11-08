package com.example.demo.Repository;

import com.example.demo.Entity.User;
import com.example.demo.Enum.Role;
import com.example.demo.Enum.Status; // <-- nhớ import
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
    List<User> findAllByRoleNot(Role role);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("""
       UPDATE User u
          SET u.status = com.example.demo.Enum.Status.suspended
        WHERE u.status = com.example.demo.Enum.Status.active
    """)
    int suspendAllActive();
}
