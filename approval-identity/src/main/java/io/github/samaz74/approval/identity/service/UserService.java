package io.github.samaz74.approval.identity.service;

import io.github.samaz74.approval.identity.domain.User;
import io.github.samaz74.approval.identity.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User getUserByIdEntity(Long id){
        return userRepository.findById(id).orElseThrow(()-> new RuntimeException("NotFaund"));
    }
    public String encryptPassword(String password){
        return passwordEncoder.encode(password);
    }

}
