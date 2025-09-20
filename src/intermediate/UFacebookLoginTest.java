package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UFacebookLoginTest {
	
	public void loginWithValidUsernameAndPassword()
	{
      	WebDriver driver= LaunchBrowser.chrome("https://www.facebook.com");
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("Abhi@123");
		
		WebElement Pass=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		Pass.sendKeys("12345");
	}
	public void loginWithValidUsernameAndInvalidPassword()
	{		
		WebDriver driver= LaunchBrowser.chrome("https://www.facebook.com");
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("Abhi@123");
		
		WebElement Pass=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		Pass.sendKeys("12345");
		
	}
	public void loginWithInvalidUsernameAndValidPassword()
	{
		
		WebDriver driver= LaunchBrowser.chrome("https://www.facebook.com");
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("Abhi@1234");
		
		WebElement Pass=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		Pass.sendKeys("12345");
		
	}
	public void loginWithInvalidUsernameAndInvalidPassword()
	{	
		WebDriver driver= LaunchBrowser.chrome("https://www.facebook.com");
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("Abhi@1234");
		
		WebElement Pass=driver.findElement(By.xpath("//input[@placeholder='Password']"));
		Pass.sendKeys("12345");	
	}
	
	public static void main(String[] args) {
		UFacebookLoginTest facebookLoginTest= new UFacebookLoginTest();
		facebookLoginTest.loginWithValidUsernameAndPassword();
		facebookLoginTest.loginWithValidUsernameAndInvalidPassword();
		facebookLoginTest.loginWithInvalidUsernameAndValidPassword();
		facebookLoginTest.loginWithInvalidUsernameAndInvalidPassword();
		
		
		
	}
}
