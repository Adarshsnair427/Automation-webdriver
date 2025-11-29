package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpg {
	
ChromeDriver driver;
	
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("file:///C:/Users/adars/Documents/Webpage.html.html");
    	//driver.manage().window().maximize();
    }
    
    @Test
    public void alertpg() throws Exception {
    	driver.findElement(By.xpath("html/body/input[1]")).click();
    	Thread.sleep(3000);
    	Alert a =driver.switchTo().alert();
    	String alerttxt=a.getText();
    	System.out.println(alerttxt);
    	a.accept();
    	driver.findElement(By.xpath("html/body/input[2]")).sendKeys("Adarsh");
    	driver.findElement(By.xpath("html/body/input[3]")).sendKeys("S Nair");
    	driver.findElement(By.xpath("html/body/input[4]")).click();
    	
    	
    	
    	
    	
    }
    	
    
    @After
    public void teardown() {
    	//driver.close();
    }

}
