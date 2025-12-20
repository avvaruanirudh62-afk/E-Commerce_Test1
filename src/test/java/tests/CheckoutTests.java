package tests;

import org.testng.Assert;
import org.testng.annotations.*;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.WaitUtils;

public class CheckoutTests {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("baseUrl"));
    }

    @Test(description = "User should be able to add product to cart and checkout")
    public void checkoutFlowTest() {

        // Login
        LoginPage loginPage = new LoginPage();
        loginPage.login("standard_user", "secret_sauce");

        WaitUtils.waitForUrlContains("inventory");

        // Add product
        ProductsPage productsPage = new ProductsPage();
        productsPage.addProductWithRetry();

        Assert.assertEquals(
                productsPage.getCartCount(),
                "1",
                "Cart count mismatch"
        );

        // Navigate to cart
        DriverFactory.getDriver().findElement(
                org.openqa.selenium.By.className("shopping_cart_link")
        ).click();


        CartPage cartPage = new CartPage();
        Assert.assertFalse(
                cartPage.getItemName().isEmpty(),
                "Item not present in cart"

        );
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}