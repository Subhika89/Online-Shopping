package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    By items = By.className("inventory_item");

    public int getProductCount() {
        return driver.findElements(items).size();
    }

    By firstAddToCart = By.xpath("(//button[text()='Add to cart'])[1]");
    By cartIcon = By.className("shopping_cart_badge");

    public void addFirstProductToCart() {
        click(firstAddToCart);
    }

    public String getCartCount() {
        return driver.findElement(cartIcon).getText();
    }
}