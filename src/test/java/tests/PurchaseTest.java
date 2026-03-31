package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.LoginPage;
import pages.HomePage;
import pages.CartPage;
import utils.DriverFactory;

public class PurchaseTest {

    WebDriver driver;
    LoginPage loginPage;
    HomePage homePage;
    CartPage cartPage;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        cartPage = new CartPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void addProductToCartTest() {
        homePage.addProductToCart();
        homePage.goToCart();

        Assert.assertTrue(cartPage.isProductDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}