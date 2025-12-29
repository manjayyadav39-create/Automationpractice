import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Session2 {
public static void main(String args [] )
{
	WebDriver driver = new FirefoxDriver();
	driver.get("http://www.amazon.com");
	
	Dimension d = new Dimension(200,600);
	driver.manage().window().setSize(d);
	
	Point  p = new Point(300,400);
	driver.manage().window().setPosition(p);
	
}
}
