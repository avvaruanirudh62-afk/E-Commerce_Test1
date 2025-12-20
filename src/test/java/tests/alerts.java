package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.DriverFactory;


public class alerts {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("alertsUrl"));
    }

    @Test
    public void handleJavaScriptAlert() {

        DriverFactory.getDriver()
                .findElement(By.xpath("//button[text()='Click for JS Alert']"))
                .click();

        Alert alert = DriverFactory.getDriver().switchTo().alert();
        String alertText = alert.getText();
        alert.accept();

        Assert.assertTrue(alertText.contains("JS Alert"));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

}
