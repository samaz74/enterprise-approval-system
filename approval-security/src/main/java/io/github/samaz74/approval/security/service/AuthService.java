package io.github.samaz74.approval.security.service;

import io.github.samaz74.approval.common.exception.DuplicateResourceException;
import io.github.samaz74.approval.common.exception.ResourceNotFoundException;
import io.github.samaz74.approval.identity.domain.User;
import io.github.samaz74.approval.identity.dto.CreateUserRequest;
import io.github.samaz74.approval.identity.dto.UserResponse;
import io.github.samaz74.approval.identity.dto.mapper.UserMapper;
import io.github.samaz74.approval.identity.repository.UserRepository;
import io.github.samaz74.approval.security.domain.InvalidatedToken;
import io.github.samaz74.approval.security.dto.AuthResponse;
import io.github.samaz74.approval.security.dto.LoginRequest;
import io.github.samaz74.approval.security.jwt.JwtService;
import io.github.samaz74.approval.security.repository.InvalidatedTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final InvalidatedTokenRepository invalidatedTokenRepository;
    private final UserMapper userMapper;

    public UserResponse registerUser(CreateUserRequest userRequest){
        User user = userMapper.toEntity(userRequest, passwordEncoder.encode(userRequest.getPassword()));
        if (userRepository.existsByEmailOrPersonnelCode(user.getEmail(), user.getPersonnelCode())){
            throw new DuplicateResourceException("کاربری (ایمیل، کد پرسنلی) تکراری است.");
        }else {
            return userMapper.toResponse(userRepository.save(user));
        }
    }

    public AuthResponse login(LoginRequest loginRequest){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),loginRequest.getPassword()));
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        String token = jwtService.generateToken(userPrincipal.getUsername(), userPrincipal.getRole());
        return new AuthResponse(token,userPrincipal.getUsername() , userPrincipal.getRole());
    }

    public void logOut(String token){
        String email = jwtService.extractEmail(token);
        LocalDateTime expireAt = jwtService.expiration(token);
        InvalidatedToken invalidatedToken = new InvalidatedToken(jwtService.hashToken(token),email,expireAt);
        invalidatedTokenRepository.save(invalidatedToken);
    }
}
