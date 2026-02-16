package PracticePOM;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
public class LoginTest {
	WebDriver driver;

	@BeforeClass
	void setUp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		


	}
	@Test
	void testLogin() throws InterruptedException
	{
		LoginPage1 obj = new LoginPage1(driver);
		obj.setUsername("Admin");
		Thread.sleep(2000);
		obj.setPassword("admin");
		Thread.sleep(2000);
		obj.clickLogin();
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	@AfterClass
	void tearDown() 
	{
		driver.quit();
	}

}
