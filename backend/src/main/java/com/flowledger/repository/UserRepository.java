package com.flowledger.repository;

import com.flowledger.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // REMOVE this line - no username field exists
    // Optional<User> findByUsername(String username);
    
    Optional<User> findByFullName(String fullName);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByFullName(String fullName);
    
    boolean existsByEmail(String email);
    
    @Query("SELECT ur.user FROM UserRole ur WHERE ur.role.roleName = ?1")
    List<User> findByRoleName(String roleName);
}
