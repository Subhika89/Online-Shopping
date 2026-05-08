package base;

import org.openqa.selenium.*;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void type(By loc, String val) {
        driver.findElement(loc).sendKeys(val);
    }

    public void click(By loc) {
        driver.findElement(loc).click();
    }
}