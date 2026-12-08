package io.github.samaz74.approval.identity.repository;

import io.github.samaz74.approval.identity.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findById(Long id);

    boolean existsByEmailOrPersonnelCode(String email, String personnelCode);
}
