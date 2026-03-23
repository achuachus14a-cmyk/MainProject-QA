package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FavoritesPage {

    WebDriver driver;
    WebDriverWait wait;

    public FavoritesPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // LOCATORS

    By firstProduct = By.xpath("(//h5[@data-test='product-name'])[1]");
    By favoriteBtn = By.xpath("//button[@data-test='add-to-favorites']");
    By loginLink = By.xpath("//a[contains(@href,'login')]");

    public void openFirstProduct() {

        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
    }

    public void clickFavorite() {

        wait.until(ExpectedConditions.elementToBeClickable(favoriteBtn)).click();
    }

    public boolean isLoginRequired() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(loginLink));
        return driver.findElements(loginLink).size() > 0;
    }
}