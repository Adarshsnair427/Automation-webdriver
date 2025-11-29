package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcountandtextverification {
       
ChromeDriver driver;
	
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    	//driver.manage().window().maximize();
    }
    
    @Test
    public void linkcountandtextverify() {
    	WebElement logo=driver.findElement(By.xpath("//input[@value='Create my account']"));
    	if(logo.isDisplayed()) {
    		System.out.println("Text is present !");
    	}
    	else
    	{
    		System.out.println("Text is not present !");
    	}
    
    
    List<WebElement>li=driver.findElements(By.xpath("html/body/div[1]/div/div[3]/p/a"));
	 int count=li.size();
	 for(WebElement ele:li) {
		 String link =ele.getAttribute("href");
		 String name =ele.getText();
		 
	 }
     if(count==30) {
    	 System.out.println("page has 30 links");
     }
     else
     {
    	 System.out.println("page has below 30 links, the  total links are = "+count);
     }

}
    
}
    
    

