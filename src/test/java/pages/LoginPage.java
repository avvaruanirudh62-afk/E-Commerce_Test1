package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.DriverFactory;
import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    public LoginPage() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement loginBtn;

    @FindBy(css = "[data-test='error']")
    WebElement errorMessage;

    public void login(String user, String pass) {
        WaitUtils.waitForVisibility(By.id("user-name")).sendKeys(user);
        WaitUtils.waitForVisibility(By.id("password")).sendKeys(pass);
        WaitUtils.waitForVisibility(By.id("login-button")).click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}