package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator2 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(); // upcasting
		
		driver.navigate().to("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		
		//Id
		
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("Abhijeetawad@gmail.com");
		
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys("abhi@123");
	
		
		
		
        
	}
}