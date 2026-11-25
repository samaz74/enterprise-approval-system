package io.github.samaz74.approval.identity.dto;

import io.github.samaz74.approval.identity.domain.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class UserResponse {
    private Long id;
    private String email;
    private String personnelCode;
    private String firstName;
    private String lastName;
    private Role role;
    private boolean enabled;
}
