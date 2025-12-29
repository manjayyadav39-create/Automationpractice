package LearnFileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LearnFileupload {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\manjay yadav\\Downloads\\Screenshot_2025-11-27-11-41-48-65_7b8b05d3708463e7cf21ab49d8abae19 (2).jpeg");
		
	}
}
