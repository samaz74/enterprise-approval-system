package io.github.samaz74.approval.identity.repository;

import io.github.samaz74.approval.identity.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;



public interface UserRepository extends JpaRepository<User, Long> {
}
