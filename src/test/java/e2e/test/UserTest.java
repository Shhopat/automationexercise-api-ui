package e2e.test;

import annotation.RandomUser;
import api.model.UserRequest;
import config.BaseTest;
import extension.ObserverExtension;
import extension.RandomUserExtension;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import e2e.page.MainPage;

@ExtendWith({RandomUserExtension.class, ObserverExtension.class})
public class UserTest extends BaseTest {
    private static final String ACCOUNT_DELETED_MESSAGE = "ACCOUNT DELETED!";
    private final MainPage mainPage = new MainPage();
    private UserRequest userRequest;

    @BeforeEach
    public void initDta(@RandomUser UserRequest userRequest) {
        this.userRequest = userRequest;
    }

    @Test
    public void shouldSignupAndLoginGetUsername() {
        Assertions.assertEquals(userRequest.getName(), mainPage.openLoginPage()
                .putNameAndEmailForSignup(userRequest)
                .putAllData()
                .accountCreatedToLoginYorAccount().getUsername());
    }

    @Test
    public void shouldLoginGetUserName() {
        UserRequest request = UserRequest.builder()
                .name("Alex")
                .password("12345678")
                .email("gumakov1121@gmail.com")
                .build();
        Assertions.assertEquals(request.getName(), mainPage.openLoginPage()
                .putEmailAndPasswordForLogin(request).getUsername());
    }

    @Test
    public void shouldSignupAndDeleteAccount() {
        Assertions.assertEquals(ACCOUNT_DELETED_MESSAGE, mainPage.openLoginPage()
                .putNameAndEmailForSignup(userRequest)
                .putAllData()
                .accountCreatedToLoginYorAccount()
                .deleteAccountAndGetMessage());
    }
}
