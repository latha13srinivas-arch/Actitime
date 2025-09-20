package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(linkText = "TASKS")
	private WebElement taskBtn;
	@FindBy(id = "logoutLink")
	private WebElement logoutLink ;
	@FindBy(linkText = "USERS")
	private WebElement userLink ;
	
	 public HomePage(WebDriver driver) {
	 PageFactory.initElements(driver, this);
	 
	 }
	
	 public void setUsers() {
		 userLink.click();
	 }
    public void setLogout() {
		 logoutLink.click();
	 }
     public void setTasks() {
	 taskBtn.click();
     }
}
