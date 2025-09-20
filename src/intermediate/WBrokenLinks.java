package intermediate;

import java.util.List;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WBrokenLinks {
    public static void main(String[] args) {
        WebDriver driver = LaunchBrowser.chrome("http://www.zlti.com");

        // Collect all anchor tags
        List<WebElement> anchorTags = driver.findElements(By.tagName("a"));

        for (int i = 0; i < anchorTags.size(); i++) {
            WebElement anchor = anchorTags.get(i);
            String url = anchor.getAttribute("href");

            if (url == null || url.isEmpty()) {
                System.out.println("URL is either not configured or empty for anchor tag");
                continue;
            }

            try {
                URL link = new URL(url);
                HttpURLConnection huc = (HttpURLConnection) link.openConnection();
                huc.setRequestMethod("HEAD");
                huc.connect();

                int responseCode = huc.getResponseCode();

                if (responseCode >= 400) {
                    System.out.println("Broken Link: " + url + " --> Response Code: " + responseCode);
                } else {
                    System.out.println("Valid Link: " + url + " --> Response Code: " + responseCode);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        driver.quit();
    }
}