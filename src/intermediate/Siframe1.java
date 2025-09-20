package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Siframe1 {
	public static void main(String[] args) {
		
		WebDriver driver= LaunchBrowser.chrome("https://demo.automationtesting.in/Frames.html");
		
		//driver.switchTo().frame("singleframe");  using id
		//driver.switchTo().frame(0);              using index
		
		WebElement iframe = driver.findElement(By.xpath("//iframe[@name='SingleFrame']"));
		driver.switchTo().frame(iframe);  //using webelement 
	
		
		WebElement text=driver.findElement(By.xpath("//input[@type='text']"));
		text.sendKeys("Abhijeet");
		
		
	}

}
