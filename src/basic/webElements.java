package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webElements {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(); // upcasting
		
		//driver.navigate().to("https://demo.guru99.com/test/radio.html");
		driver.navigate().to("https:www.facebook.com");
		
		
		driver.manage().window().maximize();
		
		
		//isSelected
		//driver.findElement(By.xpath("//input[@value='Option 1']")).click();
		//System.out.println(driver.findElement(By.xpath("//input[@value='Option 1']")).isSelected());
		
		//isEnabled
		//System.out.println(driver.findElement(By.xpath("//input[@value='Option 1']")).isEnabled());
		
		//isDisplayed
		//driver.findElement(By.xpath("(//a[@data-toggle='dropdown'])[1]")).click();
		//System.out.println(driver.findElement(By.xpath("(//a[text()='Flash Movie Demo'])")).isDisplayed());
		
		//getText
		//System.out.println(driver.findElement(By.xpath("(//a[@title='Home'])[2]")).getText());
		
		//clear
		//driver.findElement(By.xpath("//input[@name='email']")).sendKeys("hi");
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//input[@name='email']")).clear();
		
		WebElement abhi = driver.findElement(By.xpath("//input[@name='email']"));
		abhi.sendKeys("hi");
		Thread.sleep(2000);
		
		abhi.clear();
		
		
		
		
		
		
	}
	
}