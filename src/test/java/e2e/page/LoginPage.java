package e2e.page;

import api.model.UserRequest;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class LoginPage {
    private final SelenideElement SIGNUP_NAME = Selenide.$x("//form[@action='/signup']/input[@data-qa='signup-name']");
    private final SelenideElement SIGNUP_EMAIL = Selenide.$x("//form[@action='/signup']/input[@data-qa='signup-email']");
    private final SelenideElement BUTTON_SIGNUP = Selenide.$x("//form[@action='/signup']/button[@data-qa='signup-button']");
    private final SelenideElement LOGIN_EMAIL = Selenide.$x("//input[@data-qa='login-email']");
    private final SelenideElement LOGIN_PASSWORD = Selenide.$x("//input[@data-qa='login-password']");
    private final SelenideElement BUTTON_LOGIN = Selenide.$x("//form[@action='/login']/button[@data-qa='login-button']");

    public SignupFormPage putNameAndEmailForSignup(UserRequest userRequest) {
        SIGNUP_NAME.setValue(userRequest.getName());
        SIGNUP_EMAIL.setValue(userRequest.getEmail());
        BUTTON_SIGNUP.click();
        return new SignupFormPage(userRequest);
    }

    public MainPage putEmailAndPasswordForLogin(UserRequest userRequest) {
        LOGIN_EMAIL.setValue(userRequest.getEmail());
        LOGIN_PASSWORD.setValue(userRequest.getPassword());
        BUTTON_LOGIN.click();
        return new MainPage();
    }


}
