package com.actitime.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectTaskPage {
	@FindBy(xpath = "//div[text()='Add New']")
	private WebElement addNewBtn;
	@FindBy(xpath ="//div[text()='+ New Project']")
	private WebElement newProjBtn;
    @FindBy(id="projectPopup_projectNameField")
    private WebElement projNameTbx;
    @FindBy(id= "projectPopup_customerSelectorPlaceholder")
    private WebElement dropDown;
    @FindBy(linkText = "Canara")
    private WebElement dropdownOptSelect;
    @FindBy(id="projectPopup_projectDescriptionField")
    private WebElement projDesp;
    @FindBy(id="projectPopup_commitBtn")
    private WebElement createProjBtn;
    @FindBy(className = "innerHtml")
    private WebElement popupMesg;
    
    public ProjectTaskPage(WebDriver driver) {
    	PageFactory.initElements(driver, this);
    	
    }

	public WebElement getAddNewBtn() {
		return addNewBtn;
	}

	public WebElement getNewProjBtn() {
		return newProjBtn;
	}

	public WebElement getProjNameTbx() {
		return projNameTbx;
	}

	public WebElement getDropDown() {
		return dropDown;
	}

	public WebElement getDropdownOptSelect() {
		return dropdownOptSelect;
	}

	public WebElement getProjDesp() {
		return projDesp;
	}

	public WebElement getCreateProjBtn() {
		return createProjBtn;
	}

	public WebElement getPopupMesg() {
		return popupMesg;
	}

	
    
}

