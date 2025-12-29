package LearnActionInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LearnJavaExecutorinSelenium {
	
	public static void main(String args [])
	{
		WebDriver driver = new FirefoxDriver();
	      driver.get("https://testautomationpractice.blogspot.com");
	      
		  driver.manage().window().maximize();
		  
		  JavascriptExecutor as = (JavascriptExecutor)driver;
		  
		  WebElement ax = driver.findElement(By.xpath("//input[@id='name']"));
		    
		  as.executeScript("arguments[0].value='manjay'", ax);      //enter value in input field
		  
		  WebElement start = driver.findElement(By.className("start"));
		  
		  as.executeScript("arguments[0].click();", start);    //click on particular element
		  
		  as.executeScript("window.scrollBy(0,700);");  ///scroll to partivular value in down
		  
		  as.executeScript("window.scrollBy(0,-700);");  ///scroll
		  
		  as.executeScript("window.scrollTo(0,document.body.scrollHeight)");   //scroll to bottom
		  
		  
//		WebElement an = driver.findElement(By.xpath("//h2[text()='Tabs']"));
		
//		as.executeScript("arguments[0].scrollintoView(true);", an);  //   scroll to footer
		  
//		  an.executeScript("arguments[0].style.display='block';", an);   //handle hidden elment
		
// 		js.executeScript("history.go(0)");  //refresh the page  
	}

}
