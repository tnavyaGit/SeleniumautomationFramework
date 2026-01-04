package FirstTestPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	 //driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		//WebElement element1 = driver.findElement(By.xpath("//input[@name='password']"));
		//element1.sendKeys("admin123");
		
			driver.findElement(By.xpath("//button[@type='submit']")).submit();
			
			Thread.sleep(10000);
			driver.close();
			driver.quit();
			
			
			
;	
				
				
	} 




	}


