package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TScrollUpAndDown {
	public static void main(String[] args) {
		
		WebDriver driver= LaunchBrowser.chrome("https://www.naukri.com/");
		
		WebElement aboutus = driver.findElement(By.xpath("//a[@title='About us']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true)", aboutus);
		aboutus.click();
		
	}

}
