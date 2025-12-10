package util;

import org.openqa.selenium.By;

public class Locators {

    // Login Page
    public static By continueAsGuestBtn = By.xpath("//*[@data-id='btn_login_continue_as_guest']");
    public static By zipCodeInput = By.xpath("//*[@data-id='initial_zipcode_modal_input']");
    public static By zipCodeSubmitBtn = By.xpath("//*[@data-id='initial_zipcode_modal_start_shopping_button']");

    // Home Page Example
    public static By homepageTitle = By.tagName("title");
}
