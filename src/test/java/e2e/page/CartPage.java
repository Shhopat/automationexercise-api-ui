package e2e.page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class CartPage {
    private final SelenideElement HREF_BLUE_TOP = Selenide.$x("//a[@href='/product_details/1']");

    public String getNameProductFromCart() {
        return HREF_BLUE_TOP.getText();
    }
}
