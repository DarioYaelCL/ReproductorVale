package com.udelpmusic.service;

import com.udelpmusic.dto.AuthDtos.AuthResponse;
import com.udelpmusic.dto.AuthDtos.LoginRequest;
import com.udelpmusic.dto.AuthDtos.RegisterRequest;
import com.udelpmusic.entity.User;
import com.udelpmusic.exception.Exceptions.BadRequestException;
import com.udelpmusic.repository.UserRepository;
import com.udelpmusic.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new BadRequestException("Username is already taken!");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email is already in use!");
        }

        User user = new User(
                request.username(),
                request.email(),
                passwordEncoder.encode(request.password()),
                request.displayName() != null && !request.displayName().isBlank() ? request.displayName() : request.username()
        );

        userRepository.save(user);

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        String jwt = tokenProvider.generateToken(authentication);
        return new AuthResponse(jwt, user.getId(), user.getUsername(), user.getDisplayName());
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        String jwt = tokenProvider.generateToken(authentication);
        User user = userRepository.findByUsername(request.username()).orElseThrow();

        return new AuthResponse(jwt, user.getId(), user.getUsername(), user.getDisplayName());
    }
}
