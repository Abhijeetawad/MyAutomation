package intermediate;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPopup3 {
	public static void main (String[]args) {
		
		WebDriver driver = LaunchBrowser.chrome("https://the-internet.herokuapp.com/javascript_alerts");
		
		//a.accept();
		//a.dismiss();
		//a.getText();
		//a.sendKeys();
		
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		
		Alert a = driver.switchTo().alert();
		String text = a.getText();
		System.out.println(text);
		a.sendKeys("Hi");
		a.accept();
		//a.dismiss();		
	}

}
