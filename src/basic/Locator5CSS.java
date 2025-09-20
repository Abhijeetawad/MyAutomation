package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator5CSS {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(); // upcasting
		
		driver.navigate().to("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		
		//Css Selector
		
		driver.findElement(By.cssSelector("input[placeholder='Email address or phone number']")).sendKeys("abhijeetawad4@gmail.com");
		driver.findElement(By.cssSelector("input[id='pass']")).sendKeys("abhi");
		driver.findElement(By.cssSelector("button[data-testid='royal-login-button']")).click();
		
		
		
		
   }
}