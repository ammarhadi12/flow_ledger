package com.flowledger.service;

import com.flowledger.dto.AuthRequest;
import com.flowledger.dto.AuthResponse;
import com.flowledger.dto.UserRequest;
import com.flowledger.dto.UserResponse;
import com.flowledger.model.User;
import com.flowledger.repository.UserRepository;
import com.flowledger.security.JwtUtil;
import com.flowledger.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthService {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private UserService userService;
    
    public AuthResponse authenticateUser(AuthRequest authRequest) {
        try {
            // Authenticate the user
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getUsername(),
                            authRequest.getPassword()
                    )
            );
            
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // Get user details
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            User user = userRepository.findByIdWithRole(userPrincipal.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Generate JWT token
            String token = jwtUtil.generateToken(
                    user.getUsername(),
                    String.valueOf(user.getUserId()),
                    user.getRole().getRoleName()
            );
            
            return new AuthResponse(
                    token,
                    String.valueOf(user.getUserId()),
                    user.getUsername(),
                    user.getRole().getRoleName(),
                    "Authentication successful"
            );
        } catch (Exception e) {
            throw new RuntimeException("Authentication failed: " + e.getMessage());
        }
    }
    
    public AuthResponse refreshToken(String token) {
        try {
            String newToken = jwtUtil.refreshToken(token);
            if (newToken != null) {
                String userId = jwtUtil.getUserIdFromToken(newToken);
                String username = jwtUtil.getUsernameFromToken(newToken);
                String role = jwtUtil.getRoleFromToken(newToken);
                
                return new AuthResponse(
                        newToken,
                        userId,
                        username,
                        role,
                        "Token refreshed successfully"
                );
            }
            throw new RuntimeException("Cannot refresh token");
        } catch (Exception e) {
            throw new RuntimeException("Token refresh failed: " + e.getMessage());
        }
    }
    
    public UserResponse getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserPrincipal) {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            return userService.getUserById(userPrincipal.getUserId());
        }
        throw new RuntimeException("No authenticated user found");
    }
    
    public void logout() {
        SecurityContextHolder.clearContext();
    }
    
    public UserResponse registerUser(UserRequest userRequest) {
        try {
            // Create user without audit log (self-registration)
            return userService.createUser(userRequest, null);
        } catch (Exception e) {
            throw new RuntimeException("Registration failed: " + e.getMessage());
        }
    }
}
