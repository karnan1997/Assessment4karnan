package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Loginpage {
	    WebDriver driver;
	    WebDriver wait;

	    public Loginpage(WebDriver driver) {
	        this.driver=driver;
	    }
	    public void clckbuttonlogin() {
	  
		//WebElement login=driver.findElement(By.xpath("//button[text()='Log in']"));
		//login.click();
		       

	    	WebElement lgn=driver.findElement(By.xpath("//a[@id='login2']"));
	    	lgn.click();
	  
	    }

	    public void setUsername(String uname) {
	        WebElement name=driver.findElement(By.xpath("//input[@id='loginusername']"));
	        name.clear();
	        name.sendKeys(uname);
	    }

	    public void setPass(String passw) {
	        WebElement pass=driver.findElement(By.xpath("//input[@id='loginpassword']"));
	        pass.clear();
	        pass.sendKeys(passw);
	    }

	    public void clkBtn() {
	        WebElement lgn=driver.findElement(By.xpath("//button[@type 'button' and text()=login]"));
	        lgn.click();
	    }
}
