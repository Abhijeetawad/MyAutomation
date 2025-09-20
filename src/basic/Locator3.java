package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator3 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(); // upcasting
		
		driver.navigate().to("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		
		//Name
		
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("Abhijeetawad@gmail.com");
		
		
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("Abhijeetawad@gmail.com");
	
		
		
		
        
	}
}