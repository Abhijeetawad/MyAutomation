package basic;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Zpractice{
		public static void main(String[]args) throws InterruptedException, IOException {
			System.setProperty("webdriver.chrome.driver","C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
			WebDriver driver = new ChromeDriver();
			driver.get("http://www.facebook.com");
			
			//driver.navigate().to("http://instagram.com");
			
			//driver.findElement(By.xpath("//a[text()='Forgotten password?']")).click();
			
			//driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("hi");
			
			//driver.findElement(By.xpath("//a[contains(@href,'recover')]")).click();
			
			//driver.findElement(By.xpath("(//a[contains(@href,'pages')])[1]")).click();
			
			//driver.findElement(By.xpath("//a[text()='मराठी']")).click();
			
			//driver.findElement(By.xpath("(//a[contains(@href,'meta')])[2]")).click();
			
			//driver.findElement(By.xpath("//button[@name='login']")).click();
			
			//driver.findElement(By.xpath("//a[text()='Contact uploading and non-users']")).click();
			
			//driver.findElement(By.xpath("(//a[contains(@href,'help')])[2]")).click();
			
			//driver.findElement(By.xpath("//i[@class='img sp_GPvE0syHYuh sx_8e0301']")).click();
			
			//Thread.sleep(2000);
			
			//driver.findElement(By.xpath("//a[contains(@class,'uiOverlayButton')]")).click();
			
			driver.manage().window().maximize();
			
			File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			File destination = new File("C:\\Users\\abhij\\Desktop\\Automation files\\SeleniumScreenshot");
			FileHandler.copy(source, destination);
			
			
									
		}
	}

