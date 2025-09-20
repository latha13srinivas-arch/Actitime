package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserListPage {
	@FindBy(xpath = "//div[text()='Add User']")
	private WebElement addUserBtn;
	@FindBy(id = "userDataLightBox_firstNameField")
	private WebElement userFstNamTbx;
	@FindBy(id = "userDataLightBox_lastNameField")
	private WebElement userLstNamTbx;
	@FindBy(id = "userDataLightBox_emailField")
	private WebElement userEmailTbx;
	@FindBy(id = "userDataLightBox_usernameField")
	private WebElement userNameTbx;
	@FindBy(id = "userDataLightBox_passwordField" )
	private WebElement userPwdTbx;
	@FindBy(id = "userDataLightBox_passwordCopyField")
	private WebElement userRePwdTbx ;
	@FindBy(id = "userDataLightBox_commitBtn")
	private WebElement userCretBtn ;

	public UserListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getAddUserBtn() {
		return addUserBtn;
	}

	public WebElement getUserFstNamTbx() {
		return userFstNamTbx;
	}

	public WebElement getUserLstNamTbx() {
		return userLstNamTbx;
	}

	public WebElement getUserEmailTbx() {
		return userEmailTbx;
	}

	public WebElement getUserNameTbx() {
		return userNameTbx;
	}

	public WebElement getUserPwdTbx() {
		return userPwdTbx;
	}

	public WebElement getUserRePwdTbx() {
		return userRePwdTbx;
	}

	public WebElement getUserCretBtn() {
		return userCretBtn;
	}
		
	
}
