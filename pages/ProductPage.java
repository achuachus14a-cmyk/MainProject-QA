package pages;

import java.time.Duration;
import java.util.List;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // LOCATORS

    By searchBox = By.cssSelector("input[data-test='search-query']");

    By productNames = By.cssSelector("[data-test='product-name']");

    By productPrices = By.cssSelector("[data-test='product-price']");

    By toolsCategory = By.xpath("//label[contains(text(),'Tools')]");



    // ACTIONS

    public void searchProduct(String product) {

        WebElement search =
                wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

        search.clear();
        search.sendKeys(product);
    }


    public List<String> getAllProductNames() {

        List<WebElement> products =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));

        List<String> names = new ArrayList<>();

        for (WebElement p : products) {
            names.add(p.getText().toLowerCase());
        }

        return names;
    }


    public void clearSearch() {

        WebElement search =
                wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

        search.clear();
    }


    public int getProductCount() {

        List<WebElement> products =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));

        return products.size();
    }


    public boolean isProductListDisplayed() {

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));

        return driver.findElements(productNames).size() > 0;
    }


    public String getFirstProductName() {

        List<WebElement> products =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));

        return products.get(0).getText();
    }


    public String getFirstProductPrice() {

        List<WebElement> prices =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productPrices));

        return prices.get(0).getText();
    }


    public void clickFirstProduct() {

        List<WebElement> products =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));

        products.get(0).click();
    }


    public void openToolsCategory() {

        wait.until(ExpectedConditions.elementToBeClickable(toolsCategory)).click();
    }

}