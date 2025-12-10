package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(
            priority = 1,
            description = "Validate guest login with a valid ZIP code and successful navigation to homepage."
    )
    public void testGuestLoginAndZipCode() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.clickContinueAsGuest();
        Thread.sleep(8000);

        loginPage.enterZipCode("77001");
        loginPage.clickSubmitZip();
        Thread.sleep(3000);

        Assert.assertTrue(
                homePage.getTitle().contains("Shop"),
                "Homepage did not load after guest login."
        );
    }

    @Test(
            priority = 2,
            description = "Verify behavior when submitting guest login without entering a ZIP code."
    )
    public void testGuestLoginWithoutZipCode() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickContinueAsGuest();
        loginPage.clickSubmitZip();
    }

    @Test(
            priority = 3,
            description = "Verify validation message when entering an invalid ZIP code during guest login."
    )
    public void testGuestLoginWithInvalidZipCode() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickContinueAsGuest();
        loginPage.enterZipCode("ABCDE");
        loginPage.clickSubmitZip();

    }
}
