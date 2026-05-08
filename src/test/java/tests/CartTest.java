package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    @Test
    public void addToCartTest() {

        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");

        ProductPage pp = new ProductPage(driver);
        pp.addFirstProductToCart();

        Assert.assertEquals(pp.getCartCount(), "1");
    }
}