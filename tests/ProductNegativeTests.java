package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ProductPage;

public class ProductNegativeTests extends BaseTest {

    ProductPage productPage;

    @Test
    public void searchInvalidProduct() throws Exception {

        driver.get("https://practicesoftwaretesting.com/");
        productPage = new ProductPage(driver);

        String searchText = "invalidproduct123";

        productPage.searchProduct(searchText);
      
        List<String> products = productPage.getAllProductNames();

        boolean matchFound = false;

        for (String name : products) {
            if (name.contains(searchText)) {
                matchFound = true;
                break;
            }
        }

        Assert.assertFalse(matchFound);
    }

    @Test
    public void searchSpecialCharacters() throws Exception {

        driver.get("https://practicesoftwaretesting.com/");
        productPage = new ProductPage(driver);

        String searchText = "@@@###";

        productPage.searchProduct(searchText);

        List<String> products = productPage.getAllProductNames();

        boolean matchFound = false;

        for (String name : products) {
            if (name.contains(searchText)) {
                matchFound = true;
                break;
            }
        }

        Assert.assertFalse(matchFound);
    }

    @Test
    public void searchEmptyValue() throws Exception {

        driver.get("https://practicesoftwaretesting.com/");
        productPage = new ProductPage(driver);

        productPage.clearSearch();
        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("practicesoftwaretesting"));
    }

    @Test
    public void searchNumbersOnly() throws Exception {

        driver.get("https://practicesoftwaretesting.com/");
        productPage = new ProductPage(driver);

        String searchText = "123456";

        productPage.searchProduct(searchText);

        List<String> products = productPage.getAllProductNames();

        boolean matchFound = false;

        for (String name : products) {
            if (name.contains(searchText)) {
                matchFound = true;
                break;
            }
        }

        Assert.assertFalse(matchFound);
    }

    @Test
    public void searchLongText() throws Exception {

        driver.get("https://practicesoftwaretesting.com/");
        productPage = new ProductPage(driver);

        String searchText = "thisisaverylongproductsearchtextthatshouldnotexist";

        productPage.searchProduct(searchText);

        List<String> products = productPage.getAllProductNames();

        boolean matchFound = false;

        for (String name : products) {
            if (name.contains(searchText)) {
                matchFound = true;
                break;
            }
        }

        Assert.assertFalse(matchFound);
    }
}