package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	private WebDriver driver;
	private WebDriverWait wait;
	By mobileNumber = By.id("lemail");
	By continueButton = By.id("loginotp");
	By otpHeading = By.xpath("//p[contains(text(),'Verify your OTP')]");
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	public void enterMobileNumber(String mobile) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(mobileNumber));
		driver.findElement(mobileNumber).clear();
		driver.findElement(mobileNumber).sendKeys(mobile);
	}
	public void clickContinue() {
		wait.until(ExpectedConditions.elementToBeClickable(continueButton));
		driver.findElement(continueButton).click();
	}
	public boolean isMobileFieldDisplayed() {
	    return driver.findElement(mobileNumber).isDisplayed();
	}

}
