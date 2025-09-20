package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class TmouseAction4 {
	public static void main(String[] args) {
		
		WebDriver driver = LaunchBrowser.chrome("https://demoqa.com/text-box");
		
		WebElement firstname=driver.findElement(By.xpath("//input[@placeholder='Full Name']"));
		firstname.sendKeys("Abhi");
		
		Actions actions=new Actions(driver);
		
		actions.sendKeys(Keys.TAB);
		//actions.perform();
		actions.sendKeys("Abhijeetawad4@gmail.com");
		actions.sendKeys(Keys.TAB);
		actions.sendKeys("awad shirpua tq kalamb,dist dharashiv");
		actions.keyDown(Keys.CONTROL);
		actions.sendKeys("a");
		actions.sendKeys("c");
		actions.keyUp(Keys.CONTROL);
		actions.sendKeys(Keys.TAB);
		actions.keyDown(Keys.CONTROL);
		actions.sendKeys("v");
		actions.keyUp(Keys.CONTROL);
		actions.sendKeys(Keys.TAB);
		actions.sendKeys(Keys.ENTER);
		actions.build().perform();               //WE CAN USE DIRECTLY AT END
		
	}

}
