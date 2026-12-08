import io.github.samaz74.approval.identity.controller.UserController;
import io.github.samaz74.approval.identity.domain.enums.Role;
import io.github.samaz74.approval.identity.dto.CreateUserRequest;
import io.github.samaz74.approval.identity.dto.UserResponse;
import io.github.samaz74.approval.identity.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.json.JsonMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.http.MediaType;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {
    private MockMvc mockMvc;
    private final JsonMapper jsonMapper = new JsonMapper();
    @Mock
    UserService userService;
    @InjectMocks
    UserController userController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(userController)
                .build();
    }

    @Test
    void shouldCreateUserSuccessfully() throws Exception {
        CreateUserRequest createUserRequest = new CreateUserRequest("test@example.com","1234567890","Test1234","Test","User", Role.EMPLOYEE);
        UserResponse response = new UserResponse(26L, "test@example.com","1234567890","Test","User", Role.EMPLOYEE, true);
        when(userService.savedUser(any(CreateUserRequest.class))).thenReturn(response);
        mockMvc.perform(post("/api/v1/users").contentType(MediaType.APPLICATION_JSON).content(jsonMapper.writeValueAsString(createUserRequest))).andExpect(status().isCreated());

    }
}
