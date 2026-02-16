package PracticePOM;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class LoginPage1 {
	// Constructor
	// Locator
	// Action methods
	
	// Constructor
	WebDriver driver;// Declaration class variable
	public LoginPage1(WebDriver driver) // Local variable
	{
		this.driver = driver;
		// findelemet is a method
		// By.xpath("//input[@name='username']")) - this is part of locator
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
	}
	// ----------------Locator--------------------
	// WebElement
	// username=driver.findElement(By.xpath("//input[@name='username']"));
	// By is a return type
	// Locator
	By username = By.xpath("//input[@name='username']");
	By password = By.xpath("//input[@name='password']");
	By btn = By.xpath("//button[normalize-space()='Login']");
	// ---------------Action Method --------------------------------

	public void setUsername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	public void setPassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	public void clickLogin() {
		driver.findElement(btn).click();
	}
}
