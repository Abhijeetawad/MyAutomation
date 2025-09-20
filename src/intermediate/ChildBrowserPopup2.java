package intermediate;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ChildBrowserPopup2 {

    public static void main(String[] args) throws InterruptedException {
        // Launch browser and open URL
        WebDriver driver = LaunchBrowser.chrome("https://www.naukri.com/");
        
        try {
            WebElement gotIt = driver.findElement(By.xpath("//span[text()='Got it']"));
            gotIt.click();
            System.out.println("Clicked on Got it button");
        } catch (Exception e) {
            System.out.println("Got it button not found, continuing...");
        }

        // Click on "Remote"
        WebElement remote = driver.findElement(By.xpath("//a[@title='Remote']"));
        remote.click();

        // Click on "MNC"
        WebElement mnc = driver.findElement(By.xpath("//span[@title='MNC']"));
        mnc.click();

        // Click on "Analytics"
        WebElement analytics = driver.findElement(By.xpath("//a[@title='Analytics']"));
        analytics.click();

        // Wait for windows to open
        Thread.sleep(5000);

        // Get all window handles
        Set<String> handles = driver.getWindowHandles();
        Iterator<String> i = handles.iterator();


        // Loop through all windows
        while (i.hasNext()) 
        {
        	Thread.sleep(5000);
        	driver.switchTo().window(i.next());
        	String title = driver.getTitle();
        	System.out.println(title);
        	
        	if(title.contains("Mnc Jobs"))
        	{WebElement job = driver.findElement(By.xpath("(//div[@class='cust-job-tuple layout-wrapper lay-2 sjw__tuple '])[1]"));
        	job.click();
        	break;
        	}
        }
    }
}
