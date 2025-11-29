package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorspgfb {
	
ChromeDriver driver;
	//Absolutexpath
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
    }
	
	@Test
	public void loginFB() {
		driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div[1]/div/div/div/div[1]/div[1]/form/div[1]/div/div[1]/input")).sendKeys("abc@123");
		driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[2]/button")).click();
	}
	
	@After
	public void tearDown(){
		driver.close();
	}

}
