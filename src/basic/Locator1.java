package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator1 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(); // upcasting
		
		driver.navigate().to("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		
		//TagName:- tagname are not always unique, so we cant find every using tagname
		//          if found then called as locator by tagname
		
		WebElement login = driver.findElement (By.tagName("button"));
		login.click();
		
		//Id
		
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("Abhijeetawad@gmail.com");
		
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys("abhi@123");
		
		
		//Name
		
		//WebElement emaill = driver.findElement(By.name("email"));
		//emaill.sendKeys("Abhijeetawad@gmail.com");
				
				
		//WebElement password = driver.findElement(By.name("pass"));
		//password.sendKeys("Abhijeetawad@gmail.com");
        
	}
	}