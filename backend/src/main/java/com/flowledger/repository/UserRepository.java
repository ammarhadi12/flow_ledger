package com.flowledger.repository;

import com.flowledger.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByFullName(String fullName);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByFullName(String fullName);
    
    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u JOIN FETCH u.userRoles ur JOIN FETCH ur.role WHERE u.fullName = :fullName")
    Optional<User> findByFullNameWithRole(@Param("fullName") String fullName);

    @Query("SELECT u FROM User u JOIN FETCH u.userRoles ur JOIN FETCH ur.role WHERE u.email = :email")
    Optional<User> findByEmailWithRole(@Param("email") String email);

    @Query("SELECT u FROM User u JOIN FETCH u.userRoles ur JOIN FETCH ur.role WHERE u.userId = :id")
    Optional<User> findByIdWithRole(@Param("id") String id);
    
    @Query("SELECT ur.user FROM UserRole ur WHERE ur.role.roleName = ?1")
    List<User> findByRoleName(String roleName);
}
