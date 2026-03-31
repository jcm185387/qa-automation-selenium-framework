package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.LoginPage;
import utils.DriverFactory;

public class LoginTest {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @Test
    public void loginSuccess() {
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(loginPage.isLoggedIn());
    }

    @Test
    public void loginFail() {
        loginPage.login("invalid", "invalid");
        Assert.assertFalse(loginPage.isLoggedIn());
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}