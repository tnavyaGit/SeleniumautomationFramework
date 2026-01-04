package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

 WebDriver driver;
	
	private By usernameTextBox = By.name("username");
	private By passwordTextBox = By.name("password");
	private By loginClick = By.xpath("//button[@class ='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']");
	
	public LoginPage(WebDriver driver) {
		
		this.driver= driver;
	}
	
public void enterUsername(String username) 
{
	driver.findElement(usernameTextBox).clear();
	driver.findElement(usernameTextBox).sendKeys(username);
	
			
		}

public void enterPassword(String password) {
	driver.findElement(passwordTextBox).clear();
	driver.findElement(passwordTextBox).sendKeys(password);
	
	}
public void clickLogin()
{
	driver.findElement(loginClick).click();
	}
}
;