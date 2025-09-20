package com.actitime.testscript;



import java.io.IOException;


import org.apache.poi.EncryptedDocumentException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.pom.HomePage;
import com.actitime.pom.ProjectTaskPage;
import com.actitime.pom.TaskDeleteProjectPage;
@Listeners(com.actitime.generic.ListernerImplimentation.class)

public class ProjectModule extends BaseClass{
	@Test
	
public void createProject() throws EncryptedDocumentException, IOException, InterruptedException {
		
	String projName = f.readExcelData("createProject", 1, 1);
	String projDesc = f.readExcelData("createProject", 1, 2);
	HomePage h = new HomePage(driver);
	h.setTasks();
	ProjectTaskPage pt = new ProjectTaskPage(driver);
	pt.getAddNewBtn().click();
	Thread.sleep(2000);
	pt.getNewProjBtn().click();
	Thread.sleep(2000);
	pt.getProjNameTbx().sendKeys(projName);
	Thread.sleep(2000);
	pt.getDropDown().click();
	Thread.sleep(2000);
	pt.getDropdownOptSelect().click();
	Thread.sleep(2000);
	pt.getProjDesp().sendKeys(projDesc);
	Thread.sleep(2000);
	pt.getCreateProjBtn().click();
	Thread.sleep(2000);
	String mesg= pt.getPopupMesg().getText();
	Reporter.log(mesg,true);
	
	}
	@Test
	 public void deleteProject() throws EncryptedDocumentException, IOException, InterruptedException {
		 String deleteProjName= f.readExcelData("createProject", 1, 1);
		 HomePage h = new  HomePage(driver);
		 h.setTasks();
		 TaskDeleteProjectPage t = new TaskDeleteProjectPage(driver);
		 t.getProjExistTbx().sendKeys(deleteProjName);
		 Thread.sleep(2000);
		 t.getProjSettingBtn().click();
		 Thread.sleep(2000);
		 t.getProjActionBtn().click();
		 Thread.sleep(2000);
		 t.getProjdeletBtn().click();
		 Thread.sleep(2000);
		 t.getProjdeletPermtBtn().click();
		 Thread.sleep(2000);
		String deleteprojPopup = t.getProjDeletePopup().getText();
		Assert.assertEquals(deleteprojPopup, "Project '"+deleteProjName+"' has been deleted");
		 
		 
		 
		 
		 
	 }
	
	
		
		
	 
	 //Below lines need to delete once we create a implimenation of above lines
	//driver.findElement(By.linkText("TASKS")).click();
	//driver.findElement(By.xpath("//div[text()='Add New']")).click();
	//driver.findElement(By.xpath("//div[text()='+ New Project']")).click();
	//driver.findElement(By.id("projectPopup_projectNameField")).sendKeys("QSP Bank");
	//driver.findElement(By.id("projectPopup_customerSelectorPlaceholder")).click();
	//driver.findElement(By.linkText("Canara")).click();
	//driver.findElement(By.id("projectPopup_projectDescriptionField")).sendKeys("Creted user in QspBank");
	//driver.findElement(By.id("projectPopup_commitBtn")).click();
	//String mesg = driver.findElement(By.className("innerHtml")).getText();
	//System.out.println(mesg);
	//driver.findElement(By.id("logoutLink")).click();
	//driver.quit();
	

}
