package intermediate;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

public class Facebook {
	public static void main (String[]args) throws IOException {
		
		WebDriver driver = LaunchBrowser.chrome("https://www.facebook.com");
		
		Screenshot.ClickScreenshot(driver, "Abhi");
		
		
		
	}

}
	