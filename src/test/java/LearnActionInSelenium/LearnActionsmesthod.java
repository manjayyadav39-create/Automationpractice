package LearnActionInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class LearnActionsmesthod {
	
	public static void main(String args []) throws InterruptedException
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("https://demo.automationtesting.in/Static.html");
		
		WebElement sourcimag = driver.findElement(By.xpath("//div[@class='col-xs-10 col-xs-offset-2']//img[@id='angular']"));
		WebElement destinatin = driver.findElement(By.xpath("//div[@id='droparea']"));
		Actions act = new Actions(driver);
		
	//	act.dragAndDrop(sourcimag, destinatin).perform();
	
	//Note - While we use HTM5 draganddrop is not working on firefrox browser so we need to use clickAndHold or javaexecutor to resolve this some time its also issue on chrome 
		
		act.clickAndHold(sourcimag)
		   .moveToElement(destinatin)
		   .release()
		   .build()
		   .perform();
		
		
	}

}
