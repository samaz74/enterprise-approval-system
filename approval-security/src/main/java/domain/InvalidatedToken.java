package domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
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
    private String token;
    @NotBlank
    private String username;
    @NotNull
    private LocalDateTime expiresAt;
    @CreationTimestamp
    private LocalDateTime createAt;

    public InvalidatedToken(String token, String username,LocalDateTime expiresAt){
        this.token=token;
        this.username=username;
        this.expiresAt=expiresAt;
    }
}
