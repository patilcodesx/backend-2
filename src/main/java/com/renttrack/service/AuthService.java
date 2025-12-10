// ...existing code...
package com.renttrack.service;

import com.renttrack.dto.LoginRequest;
import com.renttrack.dto.LoginResponse;
import com.renttrack.dto.UserDTO;
import com.renttrack.entity.User;
import com.renttrack.entity.UserRole;
import com.renttrack.repository.UserRepository;
import com.renttrack.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtTokenProvider.generateToken(user.getId(), user.getEmail());

        return LoginResponse.builder()
                .token(token)
                .email(user.getEmail())
                .name(user.getName())
                .role(user.getRole().name())
                .build();
    }

    // existing register methods...
    // ...existing code...

    public UserDTO getCurrentUser(String id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return convertToDTO(user);
    }

    // create demo users if not present (called from application startup)
    public void initializeDemoUsers() {
        createIfMissing("admin@renttrack.com", "Admin User", UserRole.ADMIN);
        createIfMissing("landlord@renttrack.com", "Demo Landlord", UserRole.LANDLORD);
        createIfMissing("tenant@renttrack.com", "Demo Tenant", UserRole.TENANT);
    }

    private void createIfMissing(String email, String name, UserRole role) {
        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isEmpty()) {
            User user = User.builder()
                    .email(email)
                    .password(passwordEncoder.encode("password"))
                    .name(name)
                    .role(role)
                    .phone(null)
                    .avatar(null)
                    .build();
            userRepository.save(user);
        }
    }

    private UserDTO convertToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .role(user.getRole().name())
                .phone(user.getPhone())
                .avatar(user.getAvatar())
                .createdAt(user.getCreatedAt())
                .build();
    }
}