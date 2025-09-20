package intermediate;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class VTable {
	public static void main(String[] args) {
		
		WebDriver driver=LaunchBrowser.chrome("https://demo.guru99.com/test/web-table-element.php");
		
		List<WebElement> headings= driver.findElements(By.xpath("//table//thead//tr//th"));
		System.out.println(headings.size());
		
		for(int i=0;i<headings.size();i++)
		{
			String header=headings.get(i).getText();
			System.out.println(header);
		}
	}

}
