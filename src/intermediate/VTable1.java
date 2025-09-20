package intermediate;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class VTable1 {
	public static void main(String[] args) {
		
		WebDriver driver=LaunchBrowser.chrome("https://demo.guru99.com/test/web-table-element.php");
		
		List<WebElement> companies= driver.findElements(By.xpath("//table//tbody//tr//td[1]"));
		List<WebElement> currentPrice= driver.findElements(By.xpath("//table//tbody//tr//td[4]"));
		
		for(int i=0;i<companies.size();i++)
		{
			String company=companies.get(i).getText();
			System.out.println(company);
		}
		
		System.out.println();
		
		for(int i=0;i<currentPrice.size();i++)
		{
			String company=currentPrice.get(i).getText();
			System.out.println(company);
		}
		
		
	}

}
