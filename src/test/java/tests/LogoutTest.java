package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.*;

public class LogoutTest extends BaseTest {

    @Test
    public void logoutTest() {

        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");

        LogoutPage lo = new LogoutPage(driver);
        lo.logoutApp();
    }
}