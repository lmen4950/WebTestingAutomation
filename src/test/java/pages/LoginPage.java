package pages;

import org.openqa.selenium.WebDriver;
import util.Locators;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickContinueAsGuest() {
        driver.findElement(Locators.continueAsGuestBtn).click();
    }

    public void enterZipCode(String zipCode) {
        driver.findElement(Locators.zipCodeInput).sendKeys(zipCode);
    }

    public void clickSubmitZip() {
        driver.findElement(Locators.zipCodeSubmitBtn).click();
    }
}
