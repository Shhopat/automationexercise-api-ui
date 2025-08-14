package e2e.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class ProductPage {
    private final SelenideElement INPUT_SEARCH_PRODUCT = Selenide.$x("//img[@id='sale_image']/following-sibling::input[@id='search_product']");
    private final SelenideElement BUTTON_SEARCH = Selenide.$x("//button[@id='submit_search']");
    private final SelenideElement ADD_TO_CART = Selenide.$x("//div[@class='productinfo text-center']/a[@data-product-id='1']");
    private final SelenideElement BUTTON_CONTINUE_SHOPPING = Selenide.$x("//button[@data-dismiss='modal']");
    private final SelenideElement HREF_CART = Selenide.$x("//li/a[@href='/view_cart']");

    public CartPage putTestForSearchAndAddToCart(String search) {
        INPUT_SEARCH_PRODUCT.setValue(search);
        BUTTON_SEARCH.click();
        ADD_TO_CART.scrollTo().shouldBe(Condition.visible).click();
        BUTTON_CONTINUE_SHOPPING.shouldBe(Condition.visible).click();
        HREF_CART.click();
        return new CartPage();


    }
}
