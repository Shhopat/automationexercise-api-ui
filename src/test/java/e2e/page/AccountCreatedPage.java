package e2e.page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class AccountCreatedPage {
    private final SelenideElement BUTTON_CONTINUE = Selenide.$x("//a[@data-qa='continue-button']");

    public MainPage accountCreatedToLoginYorAccount() {
        BUTTON_CONTINUE.click();
        return new MainPage();
    }


}
