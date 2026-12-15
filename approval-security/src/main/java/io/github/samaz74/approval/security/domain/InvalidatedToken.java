package io.github.samaz74.approval.security.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "invalidated_token")
@SequenceGenerator(name = "SEQ_InvalidatedToken", sequenceName = "SEQ_InvalidatedToken", allocationSize = 1)
public class InvalidatedToken {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_InvalidatedToken" )
    private Long id;
    @NotBlank
    @Size(min = 64, max = 64)
    @Column(name = "token_hash" , unique = true, nullable = false,length = 64)
    private String tokenHash;
    @NotBlank
    private String username;
    @NotNull
    private LocalDateTime expiresAt;
    @CreationTimestamp
    private LocalDateTime createAt;

    public InvalidatedToken(String tokenHash, String username, LocalDateTime expiresAt){
        this.tokenHash = tokenHash;
        this.username=username;
        this.expiresAt=expiresAt;
    }
}
