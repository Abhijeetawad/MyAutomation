package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class TMouseAction2 {
	public static void main(String[] args) {
		
		WebDriver driver=LaunchBrowser.chrome("https://www.amazon.in/");
		
		try {
		    WebElement continueBtn = driver.findElement(By.xpath("//button[@type='submit']"));
		    continueBtn.click();
		} catch (Exception e) {
		    System.out.println("Continue shopping button not displayed.");
		}
		
		WebElement element= driver.findElement(By.xpath("//a[@data-csa-c-content-id='nav_ya_signin']"));
		Actions actions= new Actions(driver);
		actions.moveToElement(element);
		actions.perform();
		
		
		WebElement element1= driver.findElement(By.xpath("//span[text()='Your Recommendations']"));
		element1.click();		
		
		
	}

}





