package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Responsecodefblogin {
ChromeDriver driver;
	
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://www.facebook.com");
    	//driver.manage().window().maximize();
    }
    
    @Test
    public void responsecodefblogin() throws Exception {
    	List <WebElement> li=driver.findElements(By.tagName("a"));
    	for(WebElement ele:li) 
    	    {
    		String link=ele.getAttribute("href");
    		verifyRC(link);
    		}
     }
    
    private void verifyRC(String link) throws Exception {
    	URI ob=new URI(link);
    	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
    	int responseCode=con.getResponseCode();
    	
    	if(responseCode==200)
    	{
    		System.out.println(link+"------> is a successful link");
    	}
    	else if(responseCode==404)
    	{
    		System.out.println(link+"------>broken link");
    	}
    	else
    	{
    		System.out.println(link+"------>other link");
    	}

    	
	
		
	}

	@After
    public void teardown() {
    	driver.close();
    }
}
