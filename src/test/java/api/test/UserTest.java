package api.test;

import annotation.RandomUser;

import api.client.UserClient;
import api.model.UserDetails;
import api.model.UserRequest;
import api.model.Response;
import extension.ObserverExtension;
import extension.RandomUserExtension;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({RandomUserExtension.class, ObserverExtension.class})
public class UserTest {
    private static final UserClient userClient = new UserClient();
    private UserRequest userRequest;

    @BeforeEach
    public void init(TestInfo testInfo, @RandomUser UserRequest userRequest) {
        this.userRequest = userRequest;
        testInfo.getTestMethod().ifPresent(method -> {
            if (!method.getName().equals("shouldCreateUser")) {
                userClient.createUser(userRequest);
            }
        });
    }

    @Test
    public void shouldCreateUser() {
        Response response = userClient.createUser(userRequest);
        Assertions.assertEquals(201, response.getResponseCode());
        Assertions.assertEquals("User created!", response.getMessage());
    }

    @Test
    public void shouldGetResponseInvalidCreatingUser() {
        Response response = userClient.invalidCreateUserExpectStatus404(userRequest);
        Assertions.assertEquals(404, response.getResponseCode());
        Assertions.assertEquals("User not found!", response.getMessage());
    }

    @Test
    public void shouldToCheckExistUser() {
        Response response = userClient.checkRegisteredUser(userRequest);
        Assertions.assertEquals(200, response.getResponseCode());
        Assertions.assertEquals("User exists!", response.getMessage());
    }


    @Test
    public void shouldGetDetailsByEmail() {
        UserDetails userDetails = userClient.getDetailsUserByEmail(userRequest.getEmail());

        Assertions.assertEquals(userRequest.getName(), userDetails.getName());
        Assertions.assertEquals(userRequest.getAddress1(), userDetails.getAddress1());
        Assertions.assertEquals(userRequest.getEmail(), userDetails.getEmail());

    }

    @Test
    public void shouldUpdateUser() {
        Response response = userClient.updateUser(userRequest);
        Assertions.assertEquals(200, response.getResponseCode());
        Assertions.assertEquals("User updated!", response.getMessage());
    }

    @Test
    public void shouldDeleteUserByEmailAndPassword() {
        Response response = userClient.deleteUserByEmailAndPassword(userRequest);
        Assertions.assertEquals(200, response.getResponseCode());
        Assertions.assertEquals("Account deleted!", response.getMessage());
    }

    @Test
    public void shouldGetInvalidResponseDeleteUser() {
        Response response = userClient.invalidDeleteUser(userRequest);
        Assertions.assertEquals(405, response.getResponseCode());
        Assertions.assertEquals("This request method is not supported.", response.getMessage());
    }

    @Test
    public void shouldGetInvalidResponseWithStatus400() {
        Response response = userClient.notSupportedRequest(userRequest);
        Assertions.assertEquals(400, response.getResponseCode());
        Assertions.assertEquals("Bad request, email or password parameter is missing in POST request.",
                response.getMessage());
    }
}
