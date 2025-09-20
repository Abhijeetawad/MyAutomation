package practice;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Zpractice {
	public static void main (String[]args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://www.facebook.com");
		
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		
		driver.manage().window().maximize();
		driver.manage().window().minimize();
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		driver.manage().window().setSize(new Dimension(500,1000));
		driver.manage().window().setPosition(new Point(500,1000));
		
		
		driver.findElement(By.xpath("//a[@q='value']"));
		driver.findElement(By.xpath("//a[text()='value']"));
		driver.findElement(By.xpath("//a[contains(@q,'value')]"));
		
		
		File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\abhij\\Desktop\\Automation files\\SeleniumScreenshot\\abhi.jpg");
		FileHandler.copy(source, destination);
		
		
		
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> i = handles.iterator();
		
		while (i.hasNext())
		{
			driver.switchTo().window(i.next());
			System.out.println(driver.getTitle());
			
			//if(title.contains("Mnc Jobs"))
        	{WebElement job = driver.findElement(By.xpath("(//div[@class='cust-job-tuple layout-wrapper lay-2 sjw__tuple '])[1]"));
        	job.click();
        	break;
			
		}
		
				
		
		
		
	}

}
}
