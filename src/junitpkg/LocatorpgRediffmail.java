package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorpgRediffmail {
ChromeDriver driver;
	//Absolutexpath
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    	driver.manage().window().maximize();
    }
	
    @Test
    public void loginklproperty() {
    	driver.findElement(By.xpath("html/body[1]/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("100123");
    	driver.findElement(By.xpath("html/body[1]/div[2]/div[2]/form/div/div[4]/input")).click();
    }
    
    @After
    public void teardown() {
    	driver.close();
    }
}
