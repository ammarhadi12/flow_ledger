package com.flowledger.service;

import com.flowledger.dto.UserRequest;
import com.flowledger.dto.UserResponse;
import com.flowledger.model.Role;
import com.flowledger.model.User;
import com.flowledger.repository.RoleRepository;
import com.flowledger.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private AuditLogService auditLogService;
    
    public UserResponse createUser(UserRequest userRequest, String performedByUserId) {
        // Check if username already exists
        if (userRepository.existsByFullName(userRequest.getUsername())) {
            throw new RuntimeException("Username already exists: " + userRequest.getUsername());
        }
        
        // Check if email already exists
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new RuntimeException("Email already exists: " + userRequest.getEmail());
        }
        
        // Get role
        String roleName = userRequest.getRoleName();
        if (roleName == null || roleName.isEmpty()) {
            roleName = "EMPLOYEE";
        }
        
        Role role = roleRepository.findByRoleName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found with name: " + userRequest.getRoleName()));
        
        // Create user
        User user = new User(
                userRequest.getUsername(),
                userRequest.getEmail(),
                passwordEncoder.encode(userRequest.getPassword())
        );
        user.setRole(role);
        
        User savedUser = userRepository.save(user);
        
        // Audit log
        if (performedByUserId != null) {
            auditLogService.logAction("USER", String.valueOf(savedUser.getUserId()), "CREATE", performedByUserId);
        }
        
        return convertToUserResponse(savedUser);
    }
    
    @Transactional(readOnly = true)
    public UserResponse getUserById(String userId) {
        User user = userRepository.findByIdWithRole(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        return convertToUserResponse(user);
    }
    
    @Transactional(readOnly = true)
    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByFullNameWithRole(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        return convertToUserResponse(user);
    }
    
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<UserResponse> getUsersByRole(String roleName) {
        return userRepository.findByRoleName(roleName).stream()
                .map(this::convertToUserResponse)
                .collect(Collectors.toList());
    }
    
    public UserResponse updateUser(String userId, UserRequest userRequest, String performedByUserId) {
        User user = userRepository.findByIdWithRole(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        // Check if username is being changed and if it already exists
        if (!user.getUsername().equals(userRequest.getUsername()) && 
            userRepository.existsByFullName(userRequest.getUsername())) {
            throw new RuntimeException("Username already exists: " + userRequest.getUsername());
        }
        
        // Check if email is being changed and if it already exists
        if (!user.getEmail().equals(userRequest.getEmail()) && 
            userRepository.existsByEmail(userRequest.getEmail())) {
            throw new RuntimeException("Email already exists: " + userRequest.getEmail());
        }
        
        // Update user fields
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        
        // Update password if provided
        if (userRequest.getPassword() != null && !userRequest.getPassword().isEmpty()) {
            user.setPasswordHash(passwordEncoder.encode(userRequest.getPassword()));
        }
        
        // Update role if changed
        if (userRequest.getRoleName() != null && !user.getRole().getRoleName().equals(userRequest.getRoleName())) {
            Role newRole = roleRepository.findByRoleName(userRequest.getRoleName())
                    .orElseThrow(() -> new RuntimeException("Role not found with name: " + userRequest.getRoleName()));
            user.setRole(newRole);
        }
        
        User savedUser = userRepository.save(user);
        
        // Audit log
        if (performedByUserId != null) {
            auditLogService.logAction("USER", String.valueOf(savedUser.getUserId()), "UPDATE", performedByUserId);
        }
        
        return convertToUserResponse(savedUser);
    }
    
    public void deleteUser(String userId, String performedByUserId) {
        User user = userRepository.findByIdWithRole(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        
        userRepository.delete(user);
        
        // Audit log
        if (performedByUserId != null) {
            auditLogService.logAction("USER", String.valueOf(user.getUserId()), "DELETE", performedByUserId);
        }
    }
    
private UserResponse convertToUserResponse(User user) {
    return new UserResponse(
            user.getUserId().toString(),
            user.getUsername(),
            user.getEmail(),
            user.getRole().getRoleName(),
            user.getRole().getRoleId(),
            user.getCreatedAt()
    );
}
}
