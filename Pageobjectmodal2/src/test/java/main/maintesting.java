package main;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pages.cartpage;
import pages.loginpage;

public class maintesting extends loginpage{
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		loginpage loginpage=new loginpage(driver);
		loginpage.username().sendKeys("standard_user");
		loginpage.password().sendKeys("secret_sauce");
		loginpage.Login().click();
		
		cartpage cart=new cartpage(driver);
		cart.addtocartbutton().click();
		
	}
}
