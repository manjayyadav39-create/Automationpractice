package LearnScreentSHOT;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Learnscreenshot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		
//				TakesScreenshot ts = (TakesScreenshot)driver;          //we don't need to add any dependency to take a screen shot
//		File source =		ts.getScreenshotAs(OutputType.FILE);
				
//				File destination = new File("D:\\javaprojects\\AutomationPractice\\screenshot\\pic.png");
				
//				try {
//					FileUtils.copyFile(source, destination)  ;    ////here we need dependency for handle this, name is commons-io
//				} catch (IOException e) {
					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}   
				
				System.out.println("--------takescreenshot--for-particular-element");
				
				WebElement abc = driver.findElement(By.xpath("//button[@class='start']"));
				
				File source = abc.getScreenshotAs(OutputType.FILE);
				
				File destination = new File("D:\\javaprojects\\AutomationPractice\\screenshot\\element.png");
				
				try {
					FileUtils.copyFile(source, destination);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				

	}

}
