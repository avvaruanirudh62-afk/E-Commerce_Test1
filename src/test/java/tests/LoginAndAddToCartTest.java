package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;
import utils.DriverFactory;


public class LoginAndAddToCartTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("baseUrl"));
    }

    @Test
    public void loginAndAddProductTest() {
        LoginPage loginPage = new LoginPage();
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage();
        productsPage.addFirstProductToCart();

        Assert.assertEquals(productsPage.getCartCount(), "1");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}