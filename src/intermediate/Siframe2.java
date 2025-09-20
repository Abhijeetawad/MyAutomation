package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Siframe2 {
	
public static void main(String[] args) {
		
		WebDriver driver= LaunchBrowser.chrome("https://demo.automationtesting.in/Frames.html");
		
		WebElement multipleFrame = driver.findElement(By.xpath("//a[@href='#Multiple']"));
		multipleFrame.click();
		
		WebElement demo2 =driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(demo2);
		
		WebElement demo1 =driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
		driver.switchTo().frame(demo1);
		
		WebElement text =driver.findElement(By.xpath("//input[@type='text']"));
		text.sendKeys("abhijeet");
		
		driver.switchTo().defaultContent();
		
		WebElement demo3 =driver.findElement(By.xpath("//a[@href='WebTable.html']"));
		demo3.click();
		

}


}
