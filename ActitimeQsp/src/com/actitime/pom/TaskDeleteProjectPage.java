package com.actitime.pom;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskDeleteProjectPage {
	@FindBy(xpath = "//input[@placeholder=\"Start typing name ...\"]")
	private WebElement ProjExistTbx;
	@FindBy(xpath = "//span[@class='highlightToken']/../..//div[@class='editButton available']")
	private WebElement ProjSettingBtn;
	@FindBy(xpath ="//div[contains(@class,'edit_project_sliding')]//div[text()='ACTIONS']")
	private WebElement ProjActionBtn;
	@FindBy(xpath = "//div[contains(@class,'edit_project')]//div[text()='Delete']")
	private WebElement ProjdeletBtn;
	@FindBy(id="projectPanel_deleteConfirm_submitTitle")
	private WebElement projdeletPermtBtn;
	@FindBy(className = "innerHtml")
	private WebElement ProjDeletePopup;
	
	public TaskDeleteProjectPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getProjExistTbx() {
		return ProjExistTbx;
	}

	public WebElement getProjSettingBtn() {
		return ProjSettingBtn;
	}

	public WebElement getProjActionBtn() {
		return ProjActionBtn;
	}

	public WebElement getProjdeletBtn() {
		return ProjdeletBtn;
	}

	public WebElement getProjdeletPermtBtn() {
		return projdeletPermtBtn;
	}

	public WebElement getProjDeletePopup() {
		return ProjDeletePopup;
	}
}
