package intermediate;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class TMouseAction5 {
	
	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver = LaunchBrowser.chrome("https://www.globalsqa.com/demo-site/draganddrop/");
	
	WebElement iframe= driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
	driver.switchTo().frame(iframe);
	
	//drag and drop
	
	List<WebElement> images= driver.findElements(By.xpath("//li[@class='ui-widget-content ui-corner-tr ui-draggable ui-draggable-handle']"));
	WebElement trash= driver.findElement(By.xpath("//div[@id='trash']"));
	Actions action=new Actions(driver);
	
	for(int i=0;i<images.size();i++)
	{
		WebElement image= images.get(i);
		action.dragAndDrop(image,trash);
		action.perform();
		Thread.sleep(1000);
		
	}
	
	//recycle
	
	List<WebElement> recycle= driver.findElements(By.xpath("//a[@title='Recycle this image']"));
	
	for(int i=0;i<recycle.size();i++)
	{
		WebElement recyclelink= recycle.get(i);
		recyclelink.click();  
		Thread.sleep(1000);
		
	}
	

}
	
}
