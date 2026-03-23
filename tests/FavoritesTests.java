package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.FavoritesPage;

public class FavoritesTests extends BaseTest {

    @Test
    public void addProductToFavoritesAfterLogin() {

        driver.get("https://practicesoftwaretesting.com/auth/login");

        LoginPage login = new LoginPage(driver);

        login.enterEmail("achuachus14a@gmail.com");
        login.enterPassword("Nickilnicks@123");
        login.clickLogin();

        driver.get("https://practicesoftwaretesting.com/");

        FavoritesPage fav = new FavoritesPage(driver);

        fav.openFirstProduct();
        fav.clickFavorite();

        Assert.assertTrue(driver.getCurrentUrl().contains("product"));
    }

    @Test
    public void addFavoritesWithoutLogin() {

        driver.get("https://practicesoftwaretesting.com/");

        FavoritesPage fav = new FavoritesPage(driver);

        fav.openFirstProduct();
        fav.clickFavorite();

        boolean loginRequired = fav.isLoginRequired();

        Assert.assertTrue(loginRequired);
    }
}