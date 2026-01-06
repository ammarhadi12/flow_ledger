package com.flowledger.security;

import com.flowledger.model.User;
import com.flowledger.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
        // Try to find by fullName first with role, then by email with role
        User user = userRepository.findByFullNameWithRole(usernameOrEmail)
                .orElseGet(() -> userRepository.findByEmailWithRole(usernameOrEmail)
                        .orElseThrow(() -> new UsernameNotFoundException("User not found with username or email: " + usernameOrEmail)));
        
        if (user.getRole() == null) {
            throw new UsernameNotFoundException("User found but has no role assigned: " + usernameOrEmail);
        }
        
        return UserPrincipal.create(user);
    }
    
    @Transactional
    public UserDetails loadUserById(String id) {
        User user = userRepository.findByIdWithRole(id)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + id));
        
        if (user.getRole() == null) {
            throw new UsernameNotFoundException("User found but has no role assigned: " + id);
        }
        
        return UserPrincipal.create(user);
    }
}