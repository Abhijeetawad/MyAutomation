package intermediate;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class VFacebookLoginTest {

    private WebDriver driver;
    private FacebookLoginPage facebookLoginPage;

    // Test 1: Valid username and valid password
    @Test(priority = 1)
    public void loginWithValidUserNameAndPassword() {
        driver = LaunchBrowser.chrome("https://www.facebook.com");
        facebookLoginPage = new FacebookLoginPage(driver);

        facebookLoginPage.enterEmailId("Arise@gmail.com");
        facebookLoginPage.enterPassword("12345");
        facebookLoginPage.clickOnLogin();
        
        // Optional: Verify page title
        System.out.println("Page Title: " + facebookLoginPage.getPageTitle());
    }

    // Test 2: Valid username and invalid password
    @Test(priority = 2)
    public void loginWithValidUsernameAndInvalidPassword() {
        driver = LaunchBrowser.chrome("https://www.facebook.com");
        facebookLoginPage = new FacebookLoginPage(driver);

        facebookLoginPage.enterEmailId("Arise@gmail.com");
        facebookLoginPage.enterPassword("11111");
        facebookLoginPage.clickOnLogin();
        
        System.out.println("Page Title: " + facebookLoginPage.getPageTitle());
    }

    // Test 3: Invalid username and valid password
    @Test(priority = 3)
    public void loginWithInvalidUserNameAndValidPassword() {
        driver = LaunchBrowser.chrome("https://www.facebook.com");
        facebookLoginPage = new FacebookLoginPage(driver);

        facebookLoginPage.enterEmailId("A@gmail.com");
        facebookLoginPage.enterPassword("12345");
        facebookLoginPage.clickOnLogin();
        
        System.out.println("Page Title: " + facebookLoginPage.getPageTitle());
    }

    // Test 4: Invalid username and invalid password
    @Test(priority = 4)
    public void loginWithInvalidUserNameAndInvalidPassword() {
        driver = LaunchBrowser.chrome("https://www.facebook.com");
        facebookLoginPage = new FacebookLoginPage(driver);

        facebookLoginPage.enterEmailId("A@gmail.com");
        facebookLoginPage.enterPassword("11111");
        facebookLoginPage.clickOnLogin();
        
        System.out.println("Page Title: " + facebookLoginPage.getPageTitle());
    }

    // After each test, close the browser
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
