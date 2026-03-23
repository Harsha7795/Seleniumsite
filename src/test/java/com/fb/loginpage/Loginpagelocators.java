package com.fb.loginpage;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.fb.logintest.FbloginBase;
import com.report.ExtentReportUtils;



public class Loginpagelocators {
	
	@FindBy(name="email")
	WebElement usernametextbox;
	@FindBy(name="pass")
	WebElement passwordtextbox;
public Loginpagelocators() {
	PageFactory.initElements(FbloginBase.driver, this);
	
}
Logger log = LogManager.getLogger(Loginpagelocators.class);
public void  loginToApplication(String userName) {
	usernametextbox.sendKeys(userName);
	log.info("Username is entered into usernametextbox");
	ExtentReportUtils.addStep("User id is Entered");
	
	}
public void loginpassword(String password) {
	passwordtextbox.sendKeys(password);
	log.info("Password is entered into passwordtextbox");
	ExtentReportUtils.addStep("Password is Entered");
	
}
}


