package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class loginpage {
	public static WebDriver driver;
	
	public loginpage(WebDriver driver) {
		this.driver=driver;
	}
	
	public loginpage() {
		// TODO Auto-generated constructor stub
	}
	public WebElement username() {
		return driver.findElement(By.id("user-name"));
	}
	public WebElement password() {
		return driver.findElement(By.id("password"));
	
	}
	public WebElement Login() {
		return driver.findElement(By.id("login-button"));
	}
	
}
