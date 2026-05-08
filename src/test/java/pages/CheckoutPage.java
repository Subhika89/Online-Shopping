package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    By cartIcon = By.className("shopping_cart_link");
    By checkoutBtn = By.id("checkout");
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueBtn = By.id("continue");
    By finishBtn = By.id("finish");
    By successMsg = By.className("complete-header");

    public void openCart() {
        click(cartIcon);
    }

    public void clickCheckout() {
        click(checkoutBtn);
    }

    public void fillDetails(String f, String l, String p) {
        type(firstName, f);
        type(lastName, l);
        type(postalCode, p);
    }

    public void continueCheckout() {
        click(continueBtn);
    }

    public void finishOrder() {
        click(finishBtn);
    }

    public String getSuccessMessage() {
        return driver.findElement(successMsg).getText();
    }
}