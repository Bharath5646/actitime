package com.actitime.generic;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.actitime.pom.HomePage;
import com.actitime.pom.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	
	@BeforeTest
	public void openBrowser() {
		driver= new ChromeDriver();
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.close();
	}

	@BeforeMethod
	public void login() throws IOException {
		FileLib f = new FileLib();
		String url = f.getPropertyData("url");
		String un = f.getPropertyData("username");
		String pwd = f.getPropertyData("password");
		
		driver.get(url);
		LoginPage l = new LoginPage(driver);
		l.setLogin(un, pwd);				
	}
	
	@AfterMethod
	public void logout() {
		HomePage h = new HomePage(driver);
		h.setlogOut();
	}	
	
}
