package e2e.page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import config.AutomationConfig;

import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
    private final SelenideElement HREF_LOGIN = $x("//a[@href='/login']");
    private final SelenideElement USER_NAME = Selenide.$x("//i[@class='fa fa-user']/following-sibling::b");
    private final SelenideElement HREF_DELETE_ACCOUNT = Selenide.$x("//a[@href='/delete_account']");
    private final SelenideElement ACCOUNT_DELETED = Selenide.$x("//h2[@data-qa='account-deleted']/b");
    private final SelenideElement HREF_PRODUCTS = Selenide.$x("//a[@href='/products']");
    private final SelenideElement BUTTON_LABEL = Selenide.$x("//p[@class='fc-button-label']");

    public MainPage() {
        Selenide.open(AutomationConfig.BASE_URL);
    }

    public LoginPage openLoginPage() {
        if (BUTTON_LABEL.exists()) {
            BUTTON_LABEL.click();
        }
        HREF_LOGIN.click();
        return new LoginPage();
    }

    public String getUsername() {
        return USER_NAME.getText();
    }

    public String deleteAccountAndGetMessage() {
        HREF_DELETE_ACCOUNT.click();
        return ACCOUNT_DELETED.getText();
    }

    public ProductPage openProductPage() {
        HREF_PRODUCTS.click();
        return new ProductPage();
    }


}
