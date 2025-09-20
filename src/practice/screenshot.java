package practice;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class screenshot{
		public static void clickscreenshot(WebDriver river,String name) throws IOException{
			File source = ((TakesScreenshot)river).getScreenshotAs(OutputType.FILE);
			File destination = new File("C:\\Users\\abhij\\Desktop\\Automation files\\SeleniumScreenshot"+name+".jpg");
			FileHandler.copy(source,destination);
		}
	}
