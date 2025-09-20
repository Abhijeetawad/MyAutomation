package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser{
	public static WebDriver chrome(String url) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\abhij\\Desktop\\Automation files\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver drive =new ChromeDriver();
		drive.get(url);
		return drive;
	}
}