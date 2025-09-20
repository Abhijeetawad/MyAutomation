package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(); // upcasting
		
		driver.navigate().to("https://www.facebook.com");
		
		driver.manage().window().maximize();
		
		
		//xpath by attribute
		//driver.findElement(By.xpath("//input[@placeholder='Email address or phone number']")).sendKeys("abhi@gmailcom");
		
		//xpath by text
		//driver.findElement(By.xpath("//a[text()='Forgotten password?']")).click();
		
		//xpath by contains
		//driver.findElement(By.xpath("//a[contains(@href,'recover')]")).click();
		//driver.findElement(By.xpath("//a[contains(@href,'registration')]")).click();
		//driver.findElement(By.xpath("//button[contains(@data-testid,'royal')]")).click();
		
		//xpath by index
		//driver.findElement(By.xpath("(//a[contains(@href,'www.facebook.com')])[1]")).click();
		
		
		
		
		
		
		
   }
}