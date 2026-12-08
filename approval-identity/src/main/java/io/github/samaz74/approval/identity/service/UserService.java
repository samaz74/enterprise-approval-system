package io.github.samaz74.approval.identity.service;

import io.github.samaz74.approval.common.exception.DuplicateResourceException;
import io.github.samaz74.approval.common.exception.InvalidOperationException;
import io.github.samaz74.approval.identity.domain.User;
import io.github.samaz74.approval.identity.dto.CreateUserRequest;
import io.github.samaz74.approval.identity.dto.UserResponse;
import io.github.samaz74.approval.identity.dto.mapper.UserMapper;
import io.github.samaz74.approval.identity.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.constructor.ConstructorException;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public User getUserByIdEntity(Long id){
        return userRepository.findById(id).orElseThrow(()-> new RuntimeException("Not Found"));
    }
    public String encryptPassword(String password){
        return passwordEncoder.encode(password);
    }

    public UserResponse getUserById(Long id){
        return userRepository.findById(id).map(userMapper::toResponse).orElseThrow(()-> new RuntimeException("Not Found"));
    }

    public UserResponse savedUser(CreateUserRequest userRequest){
        if(userRepository.existsByEmailOrPersonnelCode(userRequest.getEmail(), userRequest.getPersonnelCode())) {
            throw new DuplicateResourceException("A user with this email or personnel code already exists");
        }
        User user = userMapper.toEntity(userRequest,encryptPassword(userRequest.getPassword()));
        User createUser = userRepository.save(user);
        return userMapper.toResponse(createUser);
    }




}
