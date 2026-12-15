package io.github.samaz74.approval.security.repository;

import io.github.samaz74.approval.security.domain.InvalidatedToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvalidatedTokenRepository extends JpaRepository<InvalidatedToken, Long> {
    boolean existsByTokenHash(String tokenHash);
}
