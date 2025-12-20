package tests;

import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.WaitUtils;
import utils.TestDataProvider;


public class LoginTests {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("baseUrl"));
    }

    @Test(
            dataProvider = "loginData",
            dataProviderClass = TestDataProvider.class,
            description = "Login test with multiple users"
    )
    public void loginTest(String username, String password, String expectedResult) {

        LoginPage loginPage = new LoginPage();
        loginPage.login(username, password);

        if (expectedResult.equals("success")) {
            WaitUtils.waitForUrlContains("inventory");
            Assert.assertTrue(
                    DriverFactory.getDriver().getCurrentUrl().contains("inventory"),
                    "Login failed for valid user"
            );
        } else {
            Assert.assertTrue(
                    loginPage.getErrorMessage().contains("locked out"),
                    "Expected error message not displayed"
            );
        }
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}