package LearnActionInSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class LearnSlider {
	public static void main(String args [])
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		
		WebElement leftslide = driver.findElement(By.xpath("//div[@id='slider-range']//span[@style='left: 0%;']"));
		
		System.out.println(leftslide.getLocation());
		
		Actions act = new Actions(driver);
		act.dragAndDropBy(leftslide, 150, 250).perform();
		
		
		WebElement rightslide = driver.findElement(By.xpath("//div[@id='slider-range']//span[@style='left: 100%;']"));
		System.out.println(rightslide.getLocation());
		act.dragAndDropBy(rightslide, -100, 0).perform();
	}

}
