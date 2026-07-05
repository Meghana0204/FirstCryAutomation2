package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;
    By searchBox = By.id("search_box");
    By addToCart = By.xpath("(//div[contains(@class,'ga_bn_btn_addcart')])[2]");
    By secondProduct = By.xpath("(//div[contains(@class,'ga_bn_btn_addcart')])[4]");
    By thirdProduct = By.xpath("(//div[contains(@class,'ga_bn_btn_addcart')])[6]");
    By cartIcon = By.id("cart_TotalCount");
    By cart = By.id("cart_TotalCount");
    By removeButton = By.xpath("(//span[contains(text(),'REMOVE')])[1]");
    By removeSuccessMessage = By.xpath("//*[contains(text(),'has been removed from your cart')]");
    By proceedButton = By.xpath("//a[contains(text(),'LOGIN TO PLACE ORDER')]");
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void searchProduct(String product) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
        wait.until(ExpectedConditions.urlContains("searchresult"));
        System.out.println(driver.getCurrentUrl());
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public void addFirstProduct() {
        WebElement button = driver.findElement(addToCart);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
        wait.until(ExpectedConditions.elementToBeClickable(button));
        button.click();
    }

    public void addSecondProduct() {
        WebElement button = driver.findElement(secondProduct);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
        wait.until(ExpectedConditions.elementToBeClickable(button));
        button.click();
    }

    public void addThirdProduct() {
        WebElement button = driver.findElement(thirdProduct);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
        wait.until(ExpectedConditions.elementToBeClickable(button));
        button.click();
    }
    public String getCartCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon));
        String count = driver.findElement(cartIcon).getText().replace("Cart", "").trim();
        System.out.println("Cart Count = " + count);
        return count;
    }
    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cart));
        driver.findElement(cart).click();
    }
    public void removeFirstProduct() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(removeButton));
        driver.findElement(removeButton).click();
        System.out.println("Clicked REMOVE");
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeSuccessMessage));
        System.out.println("Product removed successfully.");
        Thread.sleep(4000);
    }
    public void clickProceed() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedButton));
        driver.findElement(proceedButton).click();
    }
}