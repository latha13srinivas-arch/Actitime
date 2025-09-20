package com.actitime.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.actitime.pom.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	public FileLib f = new FileLib();
	@BeforeTest
	public void openBrowser() throws IOException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//instead of driver.get url below 2 lines are implimenated
		//driver.get("http://localhost/login.do");
		String url = f.readPropertyData("url");
		driver.get(url);
		}
	
	@BeforeMethod
	public void login() throws IOException {
		LoginPage l = new LoginPage(driver);
		String un = f.readPropertyData("un");
		String pwd = f.readPropertyData("pwd");
		// instead of directly writting we just passing a property data here
		l.setLoginpage(un,pwd);
		
		
		// please delete below 3 steps for above implementation like Login object creation and calling the method
		//driver.findElement(By.id("username")).sendKeys("admin");
		//driver.findElement(By.name("pwd")).sendKeys("manger");
		//driver.findElement(By.xpath("//div[text()='Login ']")).click();	
	}
	 
	@AfterMethod
    public void logout() {
    	driver.findElement(By.id("logoutLink")).click();
    }   
	
	@AfterTest
     public void closeBrowser() {
    	 driver.quit();
     }
}
