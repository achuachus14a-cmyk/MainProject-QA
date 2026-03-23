package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;

public class CartTests extends BaseTest {

    // Test 1 - Add product
    @Test
    public void addProductToCartTest() {

        CartPage cart = new CartPage(driver);

        cart.openFirstProduct();
        cart.addProductToCart();
        cart.openCart();

        int items = cart.getCartItemCount();

        Assert.assertTrue(items > 0);
    }

    // Test 2 - Verify cart item count
    @Test
    public void verifyCartItemCountTest() {

        CartPage cart = new CartPage(driver);

        cart.openFirstProduct();
        cart.addProductToCart();
        cart.openCart();

        int count = cart.getCartItemCount();

        Assert.assertTrue(count >= 1);
    }

    // Test 3 - Verify cart page opens
    @Test
    public void verifyCartPageOpensTest() {

        CartPage cart = new CartPage(driver);

        cart.openFirstProduct();
        cart.addProductToCart();
        cart.openCart();

        String url = driver.getCurrentUrl();

        System.out.println("Cart URL: " + url);

        Assert.assertTrue(url.contains("checkout"));
    }

    // Test 4 - Verify cart not empty
    @Test
    public void verifyEmptyCartTest() {

        CartPage cart = new CartPage(driver);

        cart.openFirstProduct();
        cart.addProductToCart();
        cart.openCart();

        int items = cart.getCartItemCount();

        Assert.assertTrue(items > 0);
    }

    // Test 5 - Add multiple products
    @Test
    public void addMultipleProductsTest() {

        CartPage cart = new CartPage(driver);

        cart.openFirstProduct();
        cart.addProductToCart();

        driver.navigate().back();

        cart.openFirstProduct();
        cart.addProductToCart();

        cart.openCart();

        int items = cart.getCartItemCount();

        Assert.assertTrue(items >= 1);
    }
}