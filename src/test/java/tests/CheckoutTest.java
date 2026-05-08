package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckout() {

        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");

        ProductPage pp = new ProductPage(driver);
        pp.addFirstProductToCart();

        CheckoutPage cp = new CheckoutPage(driver);

        cp.openCart();
        cp.clickCheckout();
        cp.fillDetails("subhi", "test", "600001");
        cp.continueCheckout();
        cp.finishOrder();

        Assert.assertTrue(cp.getSuccessMessage().contains("Thank you"));
    }
}