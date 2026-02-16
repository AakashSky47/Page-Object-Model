package PracticePOM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {
	// constructor
	// Locator
	// Action methods
	// ---------------------- Constructor --------------------
	WebDriver driver;
	public LoginPage2(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);// 👉 This line is mandatory.
	}
	// ------------------ Locator -------------
	@FindBy(xpath = "//input[@name='username']")
	WebElement username;
	@FindBy(xpath = "//input[@name='password']")
	WebElement password;
	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement login;
	// ---------------Action methods -------------------
	public void setUsername(String user) {
		username.sendKeys(user);
	}

	public void setPassword(String pass) {
		password.sendKeys(pass);
	}
	public void clickLogin() {
		login.click();
	}

}
