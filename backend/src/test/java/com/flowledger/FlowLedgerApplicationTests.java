package com.flowledger;

import com.flowledger.model.Role;
import com.flowledger.model.User;
import com.flowledger.repository.RoleRepository;
import com.flowledger.repository.UserRepository;
import com.flowledger.security.JwtUtil;
import com.flowledger.security.CustomUserDetailsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class FlowLedgerApplicationTests {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    
    @Test
    public void testUserCreationAndAuthentication() {
        // Get or create a test role
        Role testRole = roleRepository.findByRoleName("TEST_ROLE")
                .orElseGet(() -> {
                    Role role = new Role("TEST_ROLE", "Test Role");
                    return roleRepository.save(role);
                });
        
        // Delete existing test user if it exists to avoid conflicts
        userRepository.findByFullName("testuser").ifPresent(userRepository::delete);
        
        // Create a test user
        User testUser = new User("testuser", "test@example.com", 
                passwordEncoder.encode("testpassword"));
        testUser.setRole(testRole);
        userRepository.save(testUser);
        
        // Test JWT token generation
        String token = jwtUtil.generateToken("testuser", testUser.getUserId(), "TEST_ROLE");
        assertNotNull(token);
        assertTrue(jwtUtil.validateToken(token));
        assertEquals("testuser", jwtUtil.getUsernameFromToken(token));
        assertEquals(testUser.getUserId(), jwtUtil.getUserIdFromToken(token));
        assertEquals("TEST_ROLE", jwtUtil.getRoleFromToken(token));
        
        // Test user details loading
        var userDetails = customUserDetailsService.loadUserByUsername("testuser");
        assertNotNull(userDetails);
        assertEquals("testuser", userDetails.getUsername());
        assertEquals(testUser.getUserId(), ((com.flowledger.security.UserPrincipal) userDetails).getUserId());
        
        // Clean up
        userRepository.delete(testUser);
        // Note: We don't delete the role as it might be used by other tests or be a shared resource
    }
    
    @Test
    public void testJwtTokenValidation() {
        String validToken = jwtUtil.generateToken("testuser", "1", "USER");
        assertTrue(jwtUtil.validateToken(validToken));
        assertFalse(jwtUtil.isTokenExpired(validToken));
        
        // Test invalid token
        assertFalse(jwtUtil.validateToken("invalid.token.here"));
    }
    
    @Test
    public void testPasswordEncoding() {
        String originalPassword = "testpassword123";
        String encodedPassword = passwordEncoder.encode(originalPassword);
        
        assertNotEquals(originalPassword, encodedPassword);
        assertTrue(passwordEncoder.matches(originalPassword, encodedPassword));
        assertFalse(passwordEncoder.matches("wrongpassword", encodedPassword));
    }
}
