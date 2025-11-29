package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobuttonrediff {
ChromeDriver driver;
	
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    	//driver.manage().window().maximize();
    }
    
    @Test
    public void Radiobutton() {
    	WebElement gender=driver.findElement(By.xpath("//input[contains(@value,'m')]"));
    	if(gender.isSelected())
    	{
    		System.out.println("Radio button is selected");
    	}
    	else
    	{
    		System.out.println("Not selected");
    	}
    	
    	}
    
    @After
    public void teardown() {
    	driver.close();
    }
}
