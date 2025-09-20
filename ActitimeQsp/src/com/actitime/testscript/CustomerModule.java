package com.actitime.testscript;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.actitime.generic.BaseClass;
import com.actitime.pom.HomePage;
import com.actitime.pom.TaskDeleteCustomerPage;
import com.actitime.pom.TaskListPage;

import basics.DeleteCustomer;

@Listeners(com.actitime.generic.ListernerImplimentation.class)

public class CustomerModule extends BaseClass {
	
	@Test
	public void createCustomer() throws EncryptedDocumentException, IOException, InterruptedException {
		String cutName = f.readExcelData("createCustomer", 1, 1);
		String custDesc = f.readExcelData("createCustomer", 1, 2);
		HomePage h= new HomePage(driver);
		h.setTasks();
		TaskListPage t = new TaskListPage(driver);
		t.getAddNewBtn().click();
		Thread.sleep(2000);
		t.getNewCustBtn().click();
		Thread.sleep(2000);
		t.getCustNameTbx().sendKeys(cutName);
		Thread.sleep(2000);
		t.getCustDesTbx().sendKeys(custDesc);
		Thread.sleep(2000);
		t.getDropDown().click();
		Thread.sleep(2000);
		t.getOurCompanyLink().click();
		Thread.sleep(2000);
		t.getCreateCustBtn().click();
		Thread.sleep(2000);
		String mesg = t.getPopupMessage().getText();
		Reporter.log(mesg, true);
		// wrong need to corrcet it Assert.assertEquals(mesg, "Customer HDFC-01 has been created");
				
	}
	@Test
	  public void deleteCustomer() throws EncryptedDocumentException, IOException, InterruptedException {
			String deletecustName = f.readExcelData("createCustomer", 1, 1);
			HomePage h= new HomePage(driver);
			h.setTasks();
			TaskDeleteCustomerPage d= new TaskDeleteCustomerPage(driver);
			d.getCustTexBt().sendKeys(deletecustName);
			Thread.sleep(2000);
			d.getCustSettingBtn().click();
			Thread.sleep(2000);
			d.getCustActionBtn().click();
			Thread.sleep(2000);
			d.getCustDeletBtn().click();
			Thread.sleep(2000);
			d.getCustDeletPermtBtn().click();
			String deletePopup = d.getDeletePopup().getText();
			Assert.assertEquals(deletePopup, "Customer '"+deletecustName+"'  has been deleted");

		}
		
		//deleted all the below lines for POM class method implementation using getter and setter methods:
		//driver.findElement(By.linkText("TASKS")).click();
		//driver.findElement(By.xpath("//div[text()='Add New']")).click();
		//driver.findElement(By.xpath("//div[text()='+ New Customer']")).click();
		//driver.findElement(By.id("customerLightBox_nameField")).sendKeys("Canara");
		//driver.findElement(By.id("customerLightBox_descriptionField")).sendKeys("Banking");
		//driver.findElement(By.id("customerLightBox_customerSelectorPlaceholder")).click();
		//driver.findElement(By.linkText("Our Company")).click();
		//driver.findElement(By.id("customerLightBox_commitBtn")).click();
		//String mesg = driver.findElement(By.className("innerHtml")).getText();
		//System.out.println(mesg);
		//driver.findElement(By.id("logoutLink")).click();
		//driver.quit();
		
		
	}


