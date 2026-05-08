package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    By user = By.id("user-name");
    By pass = By.id("password");
    By login = By.id("login-button");

    public void login(String u, String p) {
        type(user, u);
        type(pass, p);
        click(login);
    }
}