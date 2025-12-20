package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.DriverFactory;

public class iFrames {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("iframeUrl"));
    }

    @Test
    public void handleFrame() {
        // 1. Switch into the iframe
        DriverFactory.getDriver().switchTo().frame("mce_0_ifr");

        WebElement editor = DriverFactory.getDriver().findElement(By.id("tinymce"));

        // 2. Instead of editor.clear(), use Keys to delete existing content
        editor.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
        editor.sendKeys(org.openqa.selenium.Keys.BACK_SPACE);

        // 3. Type your new text
        editor.sendKeys("Handling iframe in Selenium");

        // 4. Switch back to the main page
        DriverFactory.getDriver().switchTo().defaultContent();
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

}
