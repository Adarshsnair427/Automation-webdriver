package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Containspgrediff {
	ChromeDriver driver;
	
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    	driver.manage().window().maximize();
    }
	
    @Test
    public void loginklproperty() {
    	driver.findElement(By.xpath("//input[contains(@type,'text')]")).sendKeys("Adarsh s");
    	driver.findElement(By.xpath("//input[contains(@name,'login')]")).sendKeys("Adarsh");
    	driver.findElement(By.xpath("//input[contains(@name,'btnchkavail')]")).click();
    }
    
    @After
    public void teardown() {
    	//driver.close();
    }
    }
