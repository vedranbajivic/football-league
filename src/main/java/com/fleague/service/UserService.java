package com.fleague.service;

import com.fleague.dto.AuthRequest;
import com.fleague.dto.AuthResponse;
import com.fleague.dto.UserDTO;
import com.fleague.jwt.CustomUserDetailsService;
import com.fleague.jwt.JWTService;
import com.fleague.mapper.UserMapper;
import com.fleague.model.RefreshToken;
import com.fleague.model.User;
import com.fleague.model.enums.Role;
import com.fleague.repository.RefreshTokenRepository;
import com.fleague.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class UserService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;
    private final JWTService jwtService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService customUserDetailsService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    public UserService(RefreshTokenRepository refreshTokenRepository, UserRepository userRepository, JWTService jwtService, AuthenticationManager authenticationManager, CustomUserDetailsService customUserDetailsService) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.customUserDetailsService = customUserDetailsService;
    }

    public String register(UserDTO userDTO) {
        if (userRepository.existsByUsername(userDTO.getUsername())) {
            return "Username already taken";
        }
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            return "Email already registered";
        }


        User user = UserMapper.toEntity(userDTO);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setRole(Role.USER);
        userRepository.save(user);
        return "Registration successful";
    }

    public AuthResponse login(AuthRequest authRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );

        User user = userRepository.findByUsername(authRequest.getUsername());
        UserDetails userDetails = customUserDetailsService.loadUserByUsername(user.getUsername());
        String accessToken = jwtService.generateToken(userDetails);
        RefreshToken refreshToken = createRefreshToken(user);

        return new AuthResponse(
                accessToken,
                refreshToken.getToken(),
                user.getUsername(),
                user.getRole().name()
        );
    }

    public void logout(String refreshToken) {
        refreshTokenRepository.deleteByToken(refreshToken);
    }

    public AuthResponse refreshToken(String refreshTokenString) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(refreshTokenString)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        if (refreshToken.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(refreshToken);
            throw new RuntimeException("Refresh token expired");
        }

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(refreshToken.getUser().getUsername());

        String newAccessToken = jwtService.generateToken(userDetails);
        RefreshToken newRefreshToken = createRefreshToken(refreshToken.getUser());
        refreshTokenRepository.delete(refreshToken);
        return new AuthResponse(
                newAccessToken,
                newRefreshToken.getToken(),
                newRefreshToken.getUser().getUsername(),
                newRefreshToken.getUser().getRole().name()
        );
    }

    private RefreshToken createRefreshToken(User user){
        RefreshToken token = new RefreshToken();
        token.setUser(user);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(Instant.now().plus(1, ChronoUnit.DAYS));
        return refreshTokenRepository.save(token);
    }
}
