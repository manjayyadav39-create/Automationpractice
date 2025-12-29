package LearnSwitchTo;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.sun.java.swing.plaf.windows.resources.windows;

public class LearnSwitchWindo {
	public static void main(String args []) throws InterruptedException
	{
		WebDriver driver = new FirefoxDriver();
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()='Open New Tabbed Windows ']")).click();
		
//	   String currentwindow=	driver.getWindowHandle();
	   
//	   System.out.println(currentwindow);
	
		
		driver.findElement(By.xpath("//button[text()='    click   ']")).click();
		
		Set<String> mul = driver.getWindowHandles();
		 
//		Iterator it= mul.iterator();
//		Object parent = it.next();
//	   System.out.println("parent window "+ parent);
		
//	    Object child = it.next();
//	    System.out.println("chiled window  " + child);
	    
	    
	    ArrayList<String> widows = new ArrayList<String>(mul);
	 //  System.out.println("parent" +  widows.get(0));
	 //  System.out.println("child" + widows.get(1));
	   
	//   String parrentwindow = widows.get(0);
	//   driver.switchTo().window(parrentwindow);
	//   System.out.println("parent window = " + driver.getTitle());
	   
	     String childid = widows.get(1);
	    driver.switchTo().window(childid);
	    System.out.println("child window = " + driver.getTitle());
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//a[text()='Register now!']")).click();
	}

}
