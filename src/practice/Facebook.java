package practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook{
	public static void main (String[]args) throws IOException {
		
		WebDriver drive =LaunchBrowser.chrome("http://www.facebook.com");
		screenshot.clickscreenshot(drive, "abhi");
		
		
	}
}