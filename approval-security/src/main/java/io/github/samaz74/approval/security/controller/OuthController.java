package io.github.samaz74.approval.security.controller;

import io.github.samaz74.approval.common.exception.InvalidOperationException;
import io.github.samaz74.approval.identity.dto.CreateUserRequest;
import io.github.samaz74.approval.identity.dto.UserResponse;
import io.github.samaz74.approval.security.dto.AuthResponse;
import io.github.samaz74.approval.security.dto.LoginRequest;
import io.github.samaz74.approval.security.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class OuthController {
    private final AuthService authService;
    @PostMapping("/login")
    public AuthResponse login(@RequestBody @Valid LoginRequest loginRequest){
        return authService.login(loginRequest);
    }
    @PostMapping("/logout")
    public void logout(@RequestHeader("Authorization") String authorization){
        if(authorization.startsWith("Bearer ")) {
            authService.logOut(authorization.substring(7));
        }else throw new InvalidOperationException("ERROR:BAD_REQUEST");
    }
    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse registerUser(@RequestBody @Valid CreateUserRequest userRequest){
        return authService.registerUser(userRequest);
    }

}
