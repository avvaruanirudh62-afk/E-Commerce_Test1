package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.DriverFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class fileUpload {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver()
                .get(ConfigReader.getProperties().getProperty("fileUploadUrl"));
    }

    @Test
    public void fileUploadTest() throws IOException {
        // 1. Setup the directory and file path
        String directoryPath = System.getProperty("user.dir") + File.separator + "testdata";
        String filePath = directoryPath + File.separator + "sample.txt";

        // 2. Create the 'testdata' folder if it doesn't exist
        File directory = new File(directoryPath);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // 3. Create the 'sample.txt' file with some dummy content
        String content = "This is a sample text for Selenium upload test.";
        Files.write(Paths.get(filePath), content.getBytes());

        // 4. Locate the upload element
        WebElement upload = DriverFactory.getDriver()
                .findElement(By.id("file-upload"));

        // 5. Upload the file using the dynamic path
        upload.sendKeys(filePath);

        // 6. Submit
        DriverFactory.getDriver()
                .findElement(By.id("file-submit"))
                .click();

        // 7. Verification
        String uploadedFile = DriverFactory.getDriver()
                .findElement(By.id("uploaded-files"))
                .getText();

        Assert.assertEquals(uploadedFile, "sample.txt", "The file name displayed does not match!");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
