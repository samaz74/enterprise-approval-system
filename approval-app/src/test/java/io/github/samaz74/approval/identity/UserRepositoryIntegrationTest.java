package io.github.samaz74.approval.identity;

import io.github.samaz74.approval.identity.domain.User;
import io.github.samaz74.approval.identity.domain.enums.Role;
import io.github.samaz74.approval.identity.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Optional;

@SpringBootTest
@Transactional
public class UserRepositoryIntegrationTest {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldSaveAndFindUserByEmail(){
        User user = new User("a@a.com", "1255883423", "TESTED","Test","Test", Role.EMPLOYEE);
        userRepository.saveAndFlush(user);
        entityManager.clear();
        User user2= userRepository.findByEmail("a@a.com").orElseThrow(()-> new RuntimeException("ERROR"));
        assertThat(user2.getPersonnelCode()).isEqualTo(user.getPersonnelCode());
        assertThat(user2.getId()).isNotNull();
    }

    @Test
    void shouldRejectDuplicateEmail() {
        User user = new User("a@a.com", "1255883423", "TESTED","Test","Test", Role.EMPLOYEE);
        User user2 = new User("a@a.com", "1125283423", "TESTED","Test","Test", Role.EMPLOYEE);

        userRepository.saveAndFlush(user);
        assertThatThrownBy(()-> userRepository.saveAndFlush(user2)).isInstanceOf(DataIntegrityViolationException.class);
    }

    }
