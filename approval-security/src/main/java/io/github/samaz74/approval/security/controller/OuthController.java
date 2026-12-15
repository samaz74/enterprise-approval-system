package io.github.samaz74.approval.security.controller;

import io.github.samaz74.approval.identity.dto.CreateUserRequest;
import io.github.samaz74.approval.identity.dto.UserResponse;
import io.github.samaz74.approval.security.dto.AuthResponse;
import io.github.samaz74.approval.security.dto.LoginRequest;
import io.github.samaz74.approval.security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class OuthController {
    private final AuthService authService;
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest loginRequest){
        return authService.login(loginRequest);
    }
    @PostMapping("/logout")
    public void logout(@RequestBody String token){
        authService.logOut(token);
    }
    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse registerUser(@RequestBody CreateUserRequest userRequest){
        return authService.registerUser(userRequest);
    }

}
