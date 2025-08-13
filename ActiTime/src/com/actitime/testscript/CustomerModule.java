package com.actitime.testscript;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.generic.FileLib;
import com.actitime.pom.HomePage;
import com.actitime.pom.TaskPage;

public class CustomerModule  extends BaseClass{
	
	@Test
	public void testCreateCustomer() 
	Reporter.log("Create Customer",true);
	FileLib f = new FileLib();
	String expectedCustomer = f.getExcelData("CreateCustomer", 1, 3);
	Object customerDescription = f.getExcelData("CreateCustomer", 1, 4);
	HomePage h = new HomePage(driver);
	h.setTaskTab();
	TaskPage t = new TaskPage(driver);
	t.getAddNewBtn().click();
	t.getNewCustomerOption().click();
	t.getCustomerNameTbx().sendKeys("HDFC_001");
	t.getCustomerDescriptionTbx().sendKeys("Banking Project");
	t.getSelectCustomerDD().click();
	t.getOurCompanyOption().click();
	String actualCustomer = t.getActualCustomerCreated().gettext();
	
	

}
