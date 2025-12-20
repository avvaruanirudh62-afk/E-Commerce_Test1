package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.DriverFactory;

public class CartPage {

    WebDriver driver;

    public CartPage() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "inventory_item_name")
    WebElement cartItemName;

    @FindBy(id = "checkout")
    WebElement checkoutBtn;

    public String getItemName() {
        return cartItemName.getText();
    }

    public void clickCheckout() {
        checkoutBtn.click();
    }
}