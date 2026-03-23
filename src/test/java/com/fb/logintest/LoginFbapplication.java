package com.fb.logintest;


import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;


import com.ExcelDta.Excelfile;
import com.ExcelDta.LoginProp;
import com.fb.loginpage.Loginpagelocators;
import com.report.ExtentReportUtils;


public class LoginFbapplication extends FbloginBase {
	
	@Test
	public void loginwithcredentials() throws InterruptedException, InvalidFormatException, IOException {
		Loginpagelocators nlogin = new Loginpagelocators();
		
		nlogin.loginToApplication(Excelfile.getTestData(1, 0));
		ExtentReportUtils.addStep("User id is Entered");
		Thread.sleep(3000);
		nlogin.loginpassword(LoginProp.getdata("password"));
		ExtentReportUtils.addStep("Password is Entered");
		 WebElement newbox=   driver.findElement(By.xpath("//button[text()='Log in']"));
		 
		 Actions actions = new Actions(driver);
	        actions.click(newbox).build().perform();
	        ExtentReportUtils.addStep("Login Button is Cliced");
	        

		
	}

}