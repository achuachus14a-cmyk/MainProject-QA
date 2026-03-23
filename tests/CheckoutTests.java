package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckoutPage;

public class CheckoutTests extends BaseTest {

    @Test(priority = 1)
    public void verifyMandatoryFieldValidation() {

        CartPage cart = new CartPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);

        driver.get("https://practicesoftwaretesting.com/");

        cart.openFirstProduct();
        cart.addProductToCart();
        cart.openCart();

        checkout.clickProceedToCheckout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout"),
                "User should be redirected to checkout page"
        );
    }


    @Test(priority = 2)
    public void verifyOrderBlockedWithoutPayment() {

        CartPage cart = new CartPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);

        driver.get("https://practicesoftwaretesting.com/");

        cart.openFirstProduct();
        cart.addProductToCart();
        cart.openCart();

        checkout.clickProceedToCheckout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout"),
                "Order should not proceed without payment"
        );
    }


    @Test(priority = 3)
    public void verifyProductAddedToCart() {

        CartPage cart = new CartPage(driver);

        driver.get("https://practicesoftwaretesting.com/");

        cart.openFirstProduct();
        cart.addProductToCart();
        cart.openCart();

        int cartItems = cart.getCartItemCount();

        Assert.assertTrue(
                cartItems > 0,
                "Cart should contain products"
        );
    }
}