package com.college.admission.repository;

import com.college.admission.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    List<User> findByRoleRoleName(String roleName);
    List<User> findByIsActive(Boolean isActive);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}