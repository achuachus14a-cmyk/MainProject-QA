package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // LOCATORS
    By firstProduct =
            By.xpath("(//h5[@data-test='product-name'])[1]");

    By addToCartBtn =
            By.xpath("//button[contains(text(),'Add to cart')]");

    By cartIcon =
            By.xpath("//a[@data-test='nav-cart']");

    By cartTable =
            By.xpath("//table");


    // Open first product
    public void openFirstProduct() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));

        driver.findElement(firstProduct).click();
    }


    // Add product to cart
    public void addProductToCart() {

        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn))
                .click();
    }


    // Open cart
    public void openCart() {

        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTable));
    }


    // Get cart item count
    public int getCartItemCount() {

        return driver.findElements(By.xpath("//tbody/tr")).size();
    }
}