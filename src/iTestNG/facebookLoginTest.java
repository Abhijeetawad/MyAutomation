package iTestNG;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class facebookLoginTest {

    private WebDriver driver;
    private facebookLoginPage facebookLoginPage;

    // Test 1: Valid username and valid password
    @Test(priority = 1)
    public void loginWithValidUserNameAndPassword() {
        driver = LaunchBrowser.chrome("https://www.facebook.com");
        facebookLoginPage = new facebookLoginPage(driver);

        facebookLoginPage.enterEmailId("Arise@gmail.com");
        facebookLoginPage.enterPassword("12345");
        facebookLoginPage.clickOnLogin();
    }
    
    @Test(priority = 2)
    public void loginWithValidUsernameAndInvalidPassword() {
        driver = LaunchBrowser.chrome("https://www.facebook.com");
        facebookLoginPage = new facebookLoginPage(driver);

        facebookLoginPage.enterEmailId("Arise@gmail.com");
        facebookLoginPage.enterPassword("11111");
        facebookLoginPage.clickOnLogin();
    }
    @Test(priority = 3)
    public void loginWithInvalidUserNameAndValidPassword() {
        driver = LaunchBrowser.chrome("https://www.facebook.com");
        facebookLoginPage = new facebookLoginPage(driver);

        facebookLoginPage.enterEmailId("A@gmail.com");
        facebookLoginPage.enterPassword("12345");
        facebookLoginPage.clickOnLogin();
    }
    @Test(priority = 4)
    public void loginWithInvalidUserNameAndInvalidPassword() {
        driver = LaunchBrowser.chrome("https://www.facebook.com");
        facebookLoginPage = new facebookLoginPage(driver);

        facebookLoginPage.enterEmailId("A@gmail.com");
        facebookLoginPage.enterPassword("11111");
        facebookLoginPage.clickOnLogin();
    }

    // After each test, close the browser
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
