package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class zpractice {
	
	public static void main(String[] args) {
		WebDriver driver = LaunchBrowser.chrome("https://demoqa.com/text-box");
		
		WebElement one=driver.findElement(By.xpath("//input[@placeholder='Full Name']"));
		one.sendKeys("abhi");
		
		Actions action = new Actions(driver);
		
		action.sendKeys(Keys.TAB);
		action.sendKeys("abhijeetawad4@gmail.com");
		action.sendKeys(Keys.TAB);
		action.sendKeys("awad shirpura");
		action.keyDown(Keys.CONTROL);
		action.sendKeys("a");
		action.sendKeys("c");
		action.keyUp(Keys.CONTROL);
		action.sendKeys(Keys.TAB);
		action.keyDown(Keys.CONTROL);
		action.sendKeys("v");
		action.keyUp(Keys.CONTROL);
		action.sendKeys(Keys.TAB);
		action.sendKeys(Keys.ENTER);
		action.build().perform();
		
		
		
		
	}

}
