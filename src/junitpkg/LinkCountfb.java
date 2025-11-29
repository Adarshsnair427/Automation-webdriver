package junitpkg;



import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class LinkCountfb {
       
ChromeDriver driver;
	
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://www.facebook.com/");
    	//driver.manage().window().maximize();
    }
	
    @Test
    public void linkcountfb() {
    	 List<WebElement>li=driver.findElements(By.tagName("a"));
    	 int linkcount=li.size();
    	 System.out.println("Total no of links in fb login page : "+linkcount);
    	 
    	 for(WebElement ele:li) {
    		 String link=ele.getAttribute("href");
    		 String linkText=ele.getText();
    		 System.out.println(linkText+"=========>"+link);
    	 }
    } 
    
    @After
    public void teardown() {
    	//driver.close();
    }
    }


