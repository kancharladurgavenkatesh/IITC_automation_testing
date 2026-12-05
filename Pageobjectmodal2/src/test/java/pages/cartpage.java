package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class cartpage {
	static WebDriver driver;
	public cartpage(WebDriver driver) {
		this.driver=driver;
	}
	public WebElement addtocartbutton() {
		return driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']"));
	}
}
