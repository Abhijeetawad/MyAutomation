package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class TMouseAction {
	
	public static void main(String[] args) {
		
		WebDriver driver = LaunchBrowser.chrome("https://demo.guru99.com/test/simple_context_menu.html");
		
		//rightclick
		
		WebElement rightclick= driver.findElement(By.xpath("//span[text()='right click me']"));
		
		Actions actions = new Actions(driver);
		actions.contextClick(rightclick);
		actions.perform();
		
		
		//double click 
		
		driver.navigate().refresh();
		
		WebElement Double=driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		
		actions.doubleClick(Double);
		actions.perform();
		
	}

}
