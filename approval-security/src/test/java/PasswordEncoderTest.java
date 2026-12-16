import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncoderTest {
    PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    @Test
    void test() {
        String ps = passwordEncoder.encode("1234");
        System.out.println(">>>>>>>>>>>>>>>>>>: " + ps);
    }
}