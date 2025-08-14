package e2e.page;

import api.model.UserRequest;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class SignupFormPage {
    private UserRequest userRequest;

    public SignupFormPage(UserRequest userRequest) {
        this.userRequest = userRequest;
    }

    private final SelenideElement INPUT_TITLE_MR = Selenide.$x("//input[@id='id_gender1']");
    private final SelenideElement INPUT_PASSWORD = Selenide.$x("//input[@data-qa='password']");
    private final SelenideElement SELECT_DAYS = Selenide.$x("//select[@data-qa='days']");
    private final SelenideElement SELECT_MONTHS = Selenide.$x("//select[@data-qa='months']");
    private final SelenideElement SELECT_YEARS = Selenide.$x("//select[@data-qa='years']");
    private final SelenideElement INPUT_NEWS_LETTER = Selenide.$x("//input[@id='newsletter']");
    private final SelenideElement INPUT_FIRST_NAME = Selenide.$x("//input[@data-qa='first_name']");
    private final SelenideElement INPUT_LAST_NAME = Selenide.$x("//input[@data-qa='last_name']");
    private final SelenideElement INPUT_COMPANY = Selenide.$x("//input[@data-qa='company']");
    private final SelenideElement INPUT_ADDRESS = Selenide.$x("//input[@data-qa='address']");
    private final SelenideElement INPUT_ADDRESS2 = Selenide.$x("//input[@data-qa='address2']");
    private final SelenideElement SELECT_COUNTRY = Selenide.$x("//select[@data-qa='country']");
    private final SelenideElement INPUT_STATE = Selenide.$x("//input[@data-qa='state']");
    private final SelenideElement INPUT_CITY = Selenide.$x("//input[@data-qa='city']");
    private final SelenideElement INPUT_ZIPCODE = Selenide.$x("//input[@data-qa='zipcode']");
    private final SelenideElement INPUT_MOBILE_NUMBER = Selenide.$x("//input[@data-qa='mobile_number']");
    private final SelenideElement BUTTON_CREATE_ACCOUNT = Selenide.$x("//button[@data-qa='create-account']");

    public AccountCreatedPage putAllData() {
        INPUT_TITLE_MR.click();
        INPUT_PASSWORD.setValue(userRequest.getPassword());
        SELECT_DAYS.selectOptionByValue(String.valueOf(userRequest.getBirth_date()));
        SELECT_MONTHS.selectOptionByValue(String.valueOf(userRequest.getBirth_month()));
        SELECT_YEARS.selectOptionByValue(String.valueOf(userRequest.getBirth_year()));
        INPUT_NEWS_LETTER.click();
        INPUT_FIRST_NAME.scrollTo().setValue(userRequest.getFirstname());
        INPUT_LAST_NAME.setValue(userRequest.getLastname());
        INPUT_COMPANY.setValue(userRequest.getCompany());
        INPUT_ADDRESS.setValue(userRequest.getAddress1());
        INPUT_ADDRESS2.setValue(userRequest.getAddress2());
        SELECT_COUNTRY.selectOptionByValue(userRequest.getCountry());
        INPUT_STATE.setValue(userRequest.getState());
        INPUT_CITY.setValue(userRequest.getCity());
        INPUT_ZIPCODE.setValue(userRequest.getZipcode());
        INPUT_MOBILE_NUMBER.setValue(userRequest.getMobile_number());
        BUTTON_CREATE_ACCOUNT.click();
        return new AccountCreatedPage();


    }

}
