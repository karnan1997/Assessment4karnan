package Testcase;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.Testbase;
import Page.Loginpage;

public class Logintest extends Testbase {

Loginpage obj;
   

    @BeforeClass
     public void objinit() {
        obj=new Loginpage(driver);
     
    }

    @Test
    public void tc001() {
    	
    	obj.clckbuttonlogin();
  
        obj.setUsername("karnan1997");
        obj.setPass("karnan123");
        obj.clkBtn();
      
    }
}
  
   