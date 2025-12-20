package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.DriverFactory;

public class fileUpload {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("fileUploadUrl"));
    }

    @Test
    public void fileUploadTest() {

        WebElement upload = DriverFactory.getDriver()
                .findElement(By.id("file-upload"));

        upload.sendKeys(System.getProperty("user.dir") + "/testdata/sample.txt");

        DriverFactory.getDriver()
                .findElement(By.id("file-submit"))
                .click();

        String uploadedFile = DriverFactory.getDriver()
                .findElement(By.id("uploaded-files"))
                .getText();

        Assert.assertEquals(uploadedFile, "sample.txt");
      }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

}
