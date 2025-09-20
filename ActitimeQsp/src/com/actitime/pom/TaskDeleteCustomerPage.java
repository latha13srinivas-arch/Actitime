package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskDeleteCustomerPage{
	@FindBy(xpath = "//input[@placeholder=\"Start typing name ...\"]")
	private WebElement custTexBt;
	@FindBy(xpath = "//span[@class='highlightToken']/../..//div[@class='editButton available']")
	private WebElement custSettingBtn;
	@FindBy(xpath ="//div[contains(@class,'edit_customer')]//div[text()='ACTIONS']")
	private WebElement custActionBtn;
	@FindBy(xpath = "//div[contains(@class,'edit_customer')]//div[text()='Delete']")
	private WebElement custDeletBtn;
	@FindBy(id="customerPanel_deleteConfirm_submitTitle")
	private WebElement custDeletPermtBtn;
	@FindBy(className = "innerHtml")
	private WebElement deletePopup;
	
	public TaskDeleteCustomerPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCustTexBt() {
		return custTexBt;
	}

	public WebElement getCustSettingBtn() {
		return custSettingBtn;
	}

	public WebElement getCustActionBtn() {
		return custActionBtn;
	}

	public WebElement getCustDeletBtn() {
		return custDeletBtn;
	}

	public WebElement getCustDeletPermtBtn() {
		return custDeletPermtBtn;
	}

	public WebElement getDeletePopup() {
		return deletePopup;
	}

	

	
	

	

}
