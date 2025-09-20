package intermediate;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ChildBrowserPopup {

    public static void main(String[] args) throws InterruptedException {
        
        // Launch browser and open Naukri
        WebDriver driver = LaunchBrowser.chrome("http://www.naukri.com/");
        
        Thread.sleep(2000);

        // Click on an element (example, modify xpath if needed)
        WebElement mnc = driver.findElement(By.xpath("//span[@title='MNC']"));
        mnc.click();

        Thread.sleep(2000);

        // Get current window handle (parent window)
        String handle = driver.getWindowHandle();
        System.out.println("Parent Window: " + handle);

        // Get all window handles
        Set<String> handles = driver.getWindowHandles();
        Iterator<String> i = handles.iterator();
        System.out.println(i.next());
        System.out.println(i.next());

        
    }
}
