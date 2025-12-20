package tests;

import api.ProductApi;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.WaitUtils;

public class UiApiIntegrationTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("baseUrl"));
    }

//    @Test(description = "Validate UI product against backend API")
//    public void uiApiProductValidation() {
//
//        LoginPage loginPage = new LoginPage();
//        loginPage.login("standard_user", "secret_sauce");
//
//        WaitUtils.waitForUrlContains("inventory");
//
//        ProductsPage productsPage = new ProductsPage();
//        String uiProduct = productsPage.getFirstProductName();
//
//        boolean existsInApi = ProductApi.isProductPresent(uiProduct);
//
//        Assert.assertTrue(
//                existsInApi,
//                "UI product not found in backend API"
//        );
//    }

    @Test(description = "Validate backend product service availability")
    public void backendProductServiceValidation() {

        boolean apiHealthy = ProductApi.isProductServiceUp();

        Assert.assertTrue(
                apiHealthy,
                "Backend product service is not available"
        );
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}