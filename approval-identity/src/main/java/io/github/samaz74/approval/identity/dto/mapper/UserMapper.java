package io.github.samaz74.approval.identity.dto.mapper;

import io.github.samaz74.approval.identity.domain.User;
import io.github.samaz74.approval.identity.dto.CreateUserRequest;
import io.github.samaz74.approval.identity.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {
    public User toEntity(CreateUserRequest userRequest,String EncodedPassword){
        return new User(userRequest.getEmail(),
                userRequest.getPersonnelCode(),
                EncodedPassword,
                userRequest.getFirstName(),
                userRequest.getLastName(),
                userRequest.getRole());
    }

    public UserResponse toResponse(User user){
        return new UserResponse(user.getId(),
                user.getEmail(),
                user.getPersonnelCode(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole(),
                user.isEnabled());
    }
}
