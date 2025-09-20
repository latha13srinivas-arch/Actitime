package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskListPage {
	@FindBy(xpath = "//div[text()='Add New']")
	private WebElement addNewBtn;
	@FindBy(xpath = "//div[text()='+ New Customer']")
	private WebElement newCustBtn;
	@FindBy(id ="customerLightBox_nameField")
	private WebElement custNameTbx;
	@FindBy(id="customerLightBox_descriptionField")
	private WebElement custDesTbx;
	@FindBy(id= "customerLightBox_customerSelectorPlaceholder")
	private WebElement dropDown;
	@FindBy(linkText = "Boston Chocolate")
	private WebElement ourCompanyLink ;
	@FindBy(id="customerLightBox_commitBtn")
	private WebElement createCustBtn ;
	@FindBy(className = "innerHtml")
	private WebElement popupMessage  ;
	
	public TaskListPage(WebDriver driver){
		PageFactory.initElements(driver, this);
	}

	public WebElement getAddNewBtn() {
		return addNewBtn;
	}

	public WebElement getNewCustBtn() {
		return newCustBtn;
	}

	public WebElement getCustNameTbx() {
		return custNameTbx;
	}

	public WebElement getCustDesTbx() {
		return custDesTbx;
	}

	public WebElement getDropDown() {
		return dropDown;
	}

	public WebElement getOurCompanyLink() {
		return ourCompanyLink;
	}

	public WebElement getCreateCustBtn() {
		return createCustBtn;
	}

	public WebElement getPopupMessage() {
		return popupMessage;
	}
	

}
