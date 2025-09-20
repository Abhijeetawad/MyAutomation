package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class TMouseAction3 {
	
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = LaunchBrowser.chrome("https://www.globalsqa.com/demo-site/draganddrop/");
		
		WebElement iframe= driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
		driver.switchTo().frame(iframe);
		
		//drag and drop
		
		WebElement image1= driver.findElement(By.xpath("(//li[@class='ui-widget-content ui-corner-tr ui-draggable ui-draggable-handle'])[1]"));
		WebElement image2= driver.findElement(By.xpath("(//li[@class='ui-widget-content ui-corner-tr ui-draggable ui-draggable-handle'])[2]"));
		WebElement image3= driver.findElement(By.xpath("(//li[@class='ui-widget-content ui-corner-tr ui-draggable ui-draggable-handle'])[3]"));
		WebElement image4= driver.findElement(By.xpath("(//li[@class='ui-widget-content ui-corner-tr ui-draggable ui-draggable-handle'])[4]"));
		
		WebElement trash= driver.findElement(By.xpath("//div[@id='trash']"));
		
		Actions actions = new Actions(driver);
		
		Thread.sleep(2000);
		
		actions.dragAndDrop(image1, trash);
		actions.perform();
		
		actions.dragAndDrop(image2, trash);
		actions.perform();
		
		actions.dragAndDrop(image3, trash);
		actions.perform();
		
		actions.dragAndDrop(image4, trash);
		actions.perform();
		
		

}
}
