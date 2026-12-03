package com.basespringboot.service;

import com.basespringboot.dto.AuthResponse;
import com.basespringboot.dto.LoginRequest;
import com.basespringboot.dto.UserRequest;
import com.basespringboot.dto.UserResponse;
import com.basespringboot.entity.User;
import com.basespringboot.exception.ResourceNotFoundException;
import com.basespringboot.repository.UserRepository;
import com.basespringboot.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthResponse register(UserRequest request) {
        UserResponse created = userService.create(request);
        String token = jwtService.generateToken(created.username());
        return new AuthResponse(token, "Bearer", created.id(), created.username());
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + authentication.getName()));
        String token = jwtService.generateToken(user.getUsername());
        return new AuthResponse(token, "Bearer", user.getId(), user.getUsername());
    }
}
