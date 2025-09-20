package basic;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver(); // upcasting
		
		//driver.get("https://www.facebook.com/"); // helps to open url on browser OR
		
		driver.navigate().to("https://www.facebook.com");
		
		//Navigation nav = driver.navigate(); OR
		//nav.back(); // back method of navigation interface, helps to go back on browser
		//nav.forward();
		
		driver.navigate().back();// method chaining
		
		Thread.sleep(1000);
		driver.navigate().forward();
		
		Thread.sleep(1000); //it will stop java execution for mentioned time 1000= 1 sec
		driver.navigate().refresh();
		
		String Title = driver.getTitle();
		System.out.println(Title);
		
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.manage().window().maximize(); // method chaining
		
		Thread.sleep(1000);
		
		//driver.manage().window().minimize();
		
		Dimension d = new Dimension(500, 1000);
		driver.manage().window().setSize(d);
		
		Thread.sleep(1000);
		
		Point p = new Point(500, 600);
		driver.manage().window().setPosition(p);
		
		Thread.sleep(1000);
		
		driver.close();
		
		
	}

}
