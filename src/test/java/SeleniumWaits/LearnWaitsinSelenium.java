package SeleniumWaits;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LearnWaitsinSelenium {
	
	public static void main(String args [])
	{
		
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.cssSelector(".wikipedia-search-input")).sendKeys("manjay");
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".wikipedia-search-button")));
		
		/*
		 * public boolean isElementVisible(By locator) {
         try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return true;
         } catch (TimeoutException e) {
        return false;
    }
}

*
*
*
*
*By searchBtn = By.cssSelector(".wikipedia-search-button");

if (isElementVisible(searchBtn)) {
    System.out.println("Element is visible");
}
*
*
*
*/
		
		FluentWait<WebDriver> waits = new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(5))
				        .pollingEvery(Duration.ofSeconds(2))
				        .ignoring(NoSuchElementException.class);
		
	WebElement element =	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));
		element.click();
		
		/*public WebElement fluentWaitForVisibility(By locator) {
    Wait<WebDriver> wait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(15))
            .pollingEvery(Duration.ofSeconds(1))
            .ignoring(NoSuchElementException.class);

    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
}*/
		
		
		
		
	}

}
