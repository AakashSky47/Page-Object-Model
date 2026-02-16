package PracticePOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleMainMethodCalling 
{
	public static void main(String[] args) 
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		LoginPage2 obj=new LoginPage2(driver);
		
		
		obj.setUsername("Admin");
		
		
		
		
	}

}
