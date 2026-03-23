package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ProductPage;

public class ProductTests extends BaseTest {

    ProductPage productPage;

    @BeforeMethod
    public void openSite() {

        driver.get("https://practicesoftwaretesting.com/");
        productPage = new ProductPage(driver);
    }

    @Test(priority = 1)
    public void verifyToolsCategoryLoads() {

        productPage.openToolsCategory();

        int count = productPage.getProductCount();

        Assert.assertTrue(count > 0);
    }

    @Test(priority = 2)
    public void verifyProductSearch() {

        productPage.searchProduct("Hammer");

        int count = productPage.getProductCount();

        Assert.assertTrue(count > 0);
    }

    @Test(priority = 3)
    public void verifyProductNameDisplayed() {

        String name = productPage.getFirstProductName();

        Assert.assertNotNull(name);
    }

    @Test(priority = 4)
    public void verifyProductPriceDisplayed() {

        String price = productPage.getFirstProductPrice();

        Assert.assertTrue(price.length() > 0);
    }

    @Test(priority = 5)
    public void verifyProductDetailsPageOpens() {

        productPage.clickFirstProduct();

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("product"));
    }
}