package LearnActionInSelenium;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LearnMouseHove {
	
	public static void main(String args [])
	{
		WebDriver driver =new FirefoxDriver();
		driver.get("https://demo.automationtesting.in/Static.html");
		
		WebElement sxc = driver.findElement(By.xpath("//a[text()='Interactions ']"));
		
		Actions action = new Actions(driver);
		 action.moveToElement(sxc).perform();    //mouse hover
		 
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5000)); //wait for specific time
		 
		 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Drag and Drop ' ]"))).click();  //click on element - explicit wwait
		 
		 
		  
		 
		wait.until((ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Static ' ]")))).click();
	}

}
