package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.DriverFactory;

public class WindowsHandling {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("windowsHandlingUrl"));
    }

    @Test
    public void handleMultipleWindows() {

        String parentWindow = DriverFactory.getDriver().getWindowHandle();

        DriverFactory.getDriver()
                .findElement(By.linkText("Click Here"))
                .click();

        for (String window : DriverFactory.getDriver().getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                DriverFactory.getDriver().switchTo().window(window);
            }
        }

        String text = DriverFactory.getDriver()
                .findElement(By.tagName("h3"))
                .getText();

        Assert.assertEquals(text, "New Window");

        DriverFactory.getDriver().close();
        DriverFactory.getDriver().switchTo().window(parentWindow);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

}
