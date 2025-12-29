package LearnDropd;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class LearnDropdown {

	public static void main(String args []) throws InterruptedException
	{
		WebDriver driver =new FirefoxDriver();
		driver.get("https://www.ironspider.ca/forms/dropdowns.htm");
		
//     WebElement slist = driver.findElement(By.name("coffee"));
		
//		Select ac = new Select(slist);
		
//		ac.selectByVisibleText("With sugar");
// 		ac.selectByIndex(3);
		
//		ac.selectByValue("cream");
		
//		System.out.println(ac.isMultiple());
		
//		List<WebElement> list = ac.getOptions();
		
//		for(WebElement ka : list)
//		{
			//System.out.println(ka.getAttribute("value"));
//			System.out.println(ka.getText());
	
		
//	for(int i=0; i<list.size(); i++)
//	{
//		System.out.println(list.get(i).getText());
//	}
	
		WebElement drop = driver.findElement(By.name("coffee2"));
		
		Select snc = new Select(drop);
		
		System.out.println(snc.isMultiple());
		
	List<WebElement>	sc = snc.getOptions();
	
/*	for(WebElement ssc : sc)
	{
	//	ssc.click();
		
	System.out.println(	ssc.getText());
	
	
	}
	
*/
	
	for(int i=0; i<sc.size();i++)
	{
		snc.selectByIndex(i);
		
	//	Thread.sleep(2000);
	//	snc.deselectByIndex(i);
	}
	
	snc.deselectAll();
	

		
	
			
//		}
		
	}
}
