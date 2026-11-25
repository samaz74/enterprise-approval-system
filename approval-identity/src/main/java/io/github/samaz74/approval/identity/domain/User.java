package io.github.samaz74.approval.identity.domain;

import io.github.samaz74.approval.identity.domain.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.NumericBooleanConverter;
import org.hibernate.type.SqlTypes;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@SequenceGenerator(name = "SEQ_USER", sequenceName = "SEQ_USER", allocationSize = 1)
@Table(name = "TBL_USER")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USER")
    private Long id;
    @Column(name = "email", nullable = false, updatable = false,unique = true)
    @Email
    private String email;
    @Column(name = "personnel_code", nullable = false, unique = true)
    private String personnelCode;
    @Column(name = "\"password\"", nullable = false, length = 100)
    private String password;
    @Column(name = "first_name",nullable = false)
    private String firstName;
    @Column(name = "last_name", nullable = false)
    private String lastName;
    @Column(name = "role", nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;
    @Column(name= "enabled",nullable = false)
    @Convert(converter = NumericBooleanConverter.class)
    @JdbcTypeCode(SqlTypes.NUMERIC)
    private boolean enabled = true;

    public User(String email, String personnelCode, String password, String firstName, String lastName, Role role) {
        this.email = email;
        this.personnelCode = personnelCode;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
    }


    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", personnelCode='" + personnelCode + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", role=" + role +
                ", enabled=" + enabled +
                '}';
    }
}
