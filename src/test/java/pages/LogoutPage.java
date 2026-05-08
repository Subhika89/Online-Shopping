package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage extends BasePage {

    public LogoutPage(WebDriver driver) {
        super(driver);
    }

    By menuBtn = By.id("react-burger-menu-btn");
    By logoutBtn = By.id("logout_sidebar_link");

    public void logoutApp() {

        driver.findElement(menuBtn).click();

        try {
            Thread.sleep(1000);
        } catch (Exception e) {}

        driver.findElement(logoutBtn).click();
    }
}