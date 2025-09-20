package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserCraetionPage {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("http://localhost/login.do");
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		driver.findElement(By.xpath("//div[text()='USERS']")).click();
		driver.findElement(By.xpath("//div[text()='Add User']")).click();
		driver.findElement(By.id("userDataLightBox_firstNameField")).sendKeys("Latha");
		driver.findElement(By.id("userDataLightBox_lastNameField")).sendKeys("Srinivas");
		driver.findElement(By.id("userDataLightBox_emailField")).sendKeys("lath.123@gmail.com");
		driver.findElement(By.id("userDataLightBox_usernameField")).sendKeys("LathaSini");
		driver.findElement(By.id("userDataLightBox_passwordField")).sendKeys("manager");
		driver.findElement(By.id("userDataLightBox_passwordCopyField")).sendKeys("manager");
		driver.findElement(By.id("userDataLightBox_commitBtn")).click();	
		
		

	}

}
