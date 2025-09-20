package intermediate;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VfacebookLoginPage {
    
    @FindBy(xpath = "//input[@id='email']")
    private WebElement email;
    
    @FindBy(xpath = "//input[@placeholder='Password']")
    private WebElement pass;
    
    // Constructor to initialize elements
    public VfacebookLoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    
    // Enter email
    public void enterEmailId(String mailId) {
        email.sendKeys(mailId);
    }
    
    // Enter password
    public void enterPassword(String password) {
        pass.sendKeys(password);
    }
    
    // Optionally, you could add a login button click method
    // Example:
    // @FindBy(xpath = "//button[@name='login']")
    // private WebElement loginButton;
    //
    // public void clickLogin() {
    //     loginButton.click();
    // }
}
