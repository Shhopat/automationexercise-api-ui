package e2e.test;

import api.model.UserRequest;
import config.BaseTest;
import e2e.page.MainPage;
import extension.ObserverExtension;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({ObserverExtension.class})
public class ProductTest extends BaseTest {
    private static final String BLUE_TOP = "Blue Top";
    private final MainPage mainPage = new MainPage();
    private UserRequest userRequest;

    @BeforeEach
    public void initData() {
        userRequest = UserRequest.builder()
                .name("Alex")
                .email("gumakov1121@gmail.com")
                .password("12345678")
                .build();
    }


    @Test
    public void shouldSearchProductAndAddCart() {
        Assertions.assertEquals(BLUE_TOP, mainPage.openLoginPage()
                .putEmailAndPasswordForLogin(userRequest)
                .openProductPage()
                .putTestForSearchAndAddToCart(BLUE_TOP).getNameProductFromCart());
    }
}
