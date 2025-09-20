package com.actitime.testscript;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.pom.HomePage;
import com.actitime.pom.UserListPage;
@Listeners(com.actitime.generic.ListernerImplimentation.class)

public class UserModule extends BaseClass {
	@Test
	public void createUser() throws EncryptedDocumentException, IOException, InterruptedException {
		String userFstName = f.readExcelData("createUser", 1, 1);
		String userLstName = f.readExcelData("createUser", 1, 2);
		String userEmail   = f.readExcelData("createUser", 1, 3);
		String userName    = f.readExcelData("createUser", 1, 4);
		String userPwd     = f.readExcelData("createUser", 1, 5);
		String userRePwd   = f.readExcelData("createUser", 1, 6);
		HomePage h = new HomePage(driver);
		h.setUsers();
		UserListPage u = new UserListPage(driver);
		u.getAddUserBtn().click();
		Thread.sleep(2000);
		u.getUserFstNamTbx().sendKeys(userFstName);
		Thread.sleep(2000);
		u.getUserLstNamTbx().sendKeys(userLstName);
		Thread.sleep(2000);
		u.getUserEmailTbx().sendKeys(userEmail);
		Thread.sleep(2000);
		u.getUserNameTbx().sendKeys(userName);
		Thread.sleep(2000);
		u.getUserPwdTbx().sendKeys(userPwd);
		Thread.sleep(2000);
		u.getUserRePwdTbx().sendKeys(userRePwd);
		Thread.sleep(2000);
		u.getUserCretBtn().click();
		
		
		
			
		}
		
		
		
	}


