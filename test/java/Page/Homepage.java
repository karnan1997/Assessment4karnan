package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Homepage {
	WebDriver driver;
	
	public Homepage( WebDriver driver) {
		this.driver=driver;
	}
	
public void nextpage() {
   
	WebElement page=driver.findElement(By.id("next2"));
	page.click();
}
    
}