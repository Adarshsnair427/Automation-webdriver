package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoverifyRediff {
       
ChromeDriver driver;
	
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    	//driver.manage().window().maximize();
    }
    
    @Test
    public void Logoverify() {
    	WebElement logo=driver.findElement(By.xpath("//img[contains(@src,'rediff')]"));
    	if(logo.isDisplayed()) {
    		System.out.println("Logo is present !");
    	}
    	else
    	{
    		System.out.println("Logo is not present !");
    	}
    }
    
    @After
    public void teardown() {
    	//driver.close();
    }
}
