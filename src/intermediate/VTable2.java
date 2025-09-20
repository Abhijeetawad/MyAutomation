package intermediate;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class VTable2 {
	public static void main(String[] args) {
		
		WebDriver driver=LaunchBrowser.chrome("https://demo.guru99.com/test/web-table-element.php");
	
		List<WebElement> currentPrice= driver.findElements(By.xpath("//table//tbody//tr//td[4]"));
		double max=0;
		int index=0;
		
		for(int i=0;i<currentPrice.size();i++)
		{
			String CurrentPrice=currentPrice.get(i).getText();
			double price=Double.parseDouble(CurrentPrice);
			//System.out.println(price);
			
			if (price>max)
			{
				max=price;
				index=i+1;
			}
			
		}
		System.out.println("maximum number is"+max);
		String companyName= driver.findElement(By.xpath("//table//tbody//tr["+index+"]//td[1]")).getText();
		System.out.println(companyName);
		
		
        double min=max;
		
		for(int i=0;i<currentPrice.size();i++)
		{
			String CurrentPrice=currentPrice.get(i).getText();
			double price=Double.parseDouble(CurrentPrice);
			//System.out.println(price);
			
			if (price<min)
			{
				min=price;
				index=i+1;
			}
			
		}
		System.out.println("minimum number is"+min);
		companyName= driver.findElement(By.xpath("//table//tbody//tr["+index+"]//td[1]")).getText();
		System.out.println(companyName);
		
		
	}
	

}
