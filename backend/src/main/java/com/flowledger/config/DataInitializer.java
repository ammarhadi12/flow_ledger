package com.flowledger.config;

import com.flowledger.model.Role;
import com.flowledger.model.User;
import com.flowledger.repository.RoleRepository;
import com.flowledger.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Create roles if they don't exist
        Role adminRole = roleRepository.findByRoleName("ADMIN")
                .orElseGet(() -> {
                    Role role = new Role("ADMIN", "Administrator role with full access");
                    return roleRepository.save(role);
                });
        
        Role managerRole = roleRepository.findByRoleName("MANAGER")
                .orElseGet(() -> {
                    Role role = new Role("MANAGER", "Manager role with management access");
                    return roleRepository.save(role);
                });
        
        Role employeeRole = roleRepository.findByRoleName("EMPLOYEE")
                .orElseGet(() -> {
                    Role role = new Role("EMPLOYEE", "Employee role with basic access");
                    return roleRepository.save(role);
                });
        
        // Create admin user if it doesn't exist
        if (!userRepository.existsByFullName("admin_user")) {
            User adminUser = new User(
                    "admin_user",
                    "admin@flowledger.com",
                    passwordEncoder.encode("password123")
            );
            adminUser.setRole(adminRole);
            User saved = userRepository.save(adminUser);
            System.out.println("Created admin user: admin_user / password123");
            System.out.println("Admin user ID: " + saved.getUserId() + ", Role: " + (saved.getRole() != null ? saved.getRole().getRoleName() : "NULL"));
        } else {
            System.out.println("Admin user already exists");
        }
        
        // Create manager user if it doesn't exist
        if (!userRepository.existsByFullName("manager_user")) {
            User managerUser = new User(
                    "manager_user",
                    "manager@flowledger.com",
                    passwordEncoder.encode("password123")
            );
            managerUser.setRole(managerRole);
            User saved = userRepository.save(managerUser);
            System.out.println("Created manager user: manager_user / password123");
            System.out.println("Manager user ID: " + saved.getUserId() + ", Role: " + (saved.getRole() != null ? saved.getRole().getRoleName() : "NULL"));
        } else {
            System.out.println("Manager user already exists");
        }
        
        // Create employee user if it doesn't exist
        if (!userRepository.existsByFullName("employee_user")) {
            User employeeUser = new User(
                    "employee_user",
                    "employee@flowledger.com",
                    passwordEncoder.encode("password123")
            );
            employeeUser.setRole(employeeRole);
            User saved = userRepository.save(employeeUser);
            System.out.println("Created employee user: employee_user / password123");
            System.out.println("Employee user ID: " + saved.getUserId() + ", Role: " + (saved.getRole() != null ? saved.getRole().getRoleName() : "NULL"));
        } else {
            System.out.println("Employee user already exists");
        }
    }
}

