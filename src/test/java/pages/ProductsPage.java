package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.DriverFactory;
import utils.WaitUtils;

import java.util.List;

public class ProductsPage {

    WebDriver driver;

    public ProductsPage() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "inventory_item")
    List<WebElement> products;

    @FindBy(css = "[data-test^='add-to-cart']")
    List<WebElement> addToCartButtons;

    @FindBy(className = "shopping_cart_badge")
    WebElement cartBadge;

    public void addFirstProductToCart() {
        WaitUtils.waitForUrlContains("inventory");

        WaitUtils.waitForClickable(
                By.cssSelector("[data-test^='add-to-cart']")
        ).click();
    }

    public String getCartCount() {
        return cartBadge.getText();
    }

    //Handle Stale Elements
    public void addProductWithRetry() {
        int attempts = 0;
        while (attempts < 2) {
            try {
                addFirstProductToCart();
                break;
            }catch (Exception e) {
                attempts++;
            }
        }
    }

    //Api
    public String getFirstProductName() {
        return products.get(0)
        .findElement(org.openqa.selenium.By.className("inventory_item_name")).getText();
    }
}