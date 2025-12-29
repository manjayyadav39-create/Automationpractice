import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;
public class Session1 {

	public static void main(String args [])
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("http://www.amazon.com");
		driver.manage().window().maximize();
	//	driver.manage().window().fullscreen(); //full screen
	//	driver.manage().window().minimize();
	//	driver.close();
		
		
	//	driver.navigate().to("http://www.facebook.com");
	//	driver.navigate().back();
	//	driver.navigate().forward();
	//	driver.navigate().refresh();
	System.out.println(	driver.getCurrentUrl());
//	System.out.println(driver.getTitle());
	System.out.println(driver.getPageSource());
	}
}
