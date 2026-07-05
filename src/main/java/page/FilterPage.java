package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FilterPage {

    private WebDriver driver;
    private WebDriverWait wait;
    By babyDiapersFilter = By.xpath("//a[contains(@aria-label,'Baby Diapers')]");
    //By moreThan40Filter = By.xpath("//a[contains(@aria-label,'More than 40')]");
    //By fourStarFilter = By.xpath("//a[contains(@aria-label,'4')]");

    public FilterPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    
    private void scrollToElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }
    
    public void applyBabyDiapersFilter() {
        scrollToElement(babyDiapersFilter);
        wait.until(ExpectedConditions.elementToBeClickable(babyDiapersFilter));
        driver.findElement(babyDiapersFilter).click();
        System.out.println("Baby Diapers filter applied");
    }

    // Print URL for verification
    public void printCurrentURL() {
        System.out.println("Current URL : " + driver.getCurrentUrl());
    }

}