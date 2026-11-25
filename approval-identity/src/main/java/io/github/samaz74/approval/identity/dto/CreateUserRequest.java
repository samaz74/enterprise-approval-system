package io.github.samaz74.approval.identity.dto;

import io.github.samaz74.approval.identity.domain.enums.Role;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class CreateUserRequest {
    @Email
    @NotBlank
    private String email;
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Personnel code must contain exactly 10 digits"
    )
    @NotBlank
    private String personnelCode;
    @NotBlank
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])[\\x21-\\x7E]{8,64}$",
            message = "Password must contain uppercase and lowercase English letters, be 8-64 characters long, and contain only printable ASCII characters without spaces"
    )
    private String password;
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    @NotNull
    private Role role;

}
