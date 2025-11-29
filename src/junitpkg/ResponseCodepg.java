package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCodepg {
ChromeDriver driver;
	
    @Before
    public void setUp() {
    	driver=new ChromeDriver();
    	driver.get("https://www.facebook.com");
    	//driver.manage().window().maximize();
    }
    
    @Test
    public void responsecode() throws Exception{
    	String link="https://www.facebook.com";
		URI ob=new URI(link);
    	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
    	int responseCode=con.getResponseCode();
    	System.out.println("Response Code is "+responseCode);
    	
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