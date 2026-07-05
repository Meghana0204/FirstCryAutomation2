package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	private WebDriver driver;
	private WebDriverWait wait;
	By login = By.xpath("//span[@aria-label='Login']");
	public HomePage(WebDriver driver) {
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void clicklogin() {
		wait.until(ExpectedConditions.elementToBeClickable(login));
		driver.findElement(login).click();
	}

}

