package com.Patym.loginpage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class PatymLoginlocator {
	@FindBy(linkText="Register now!")
	WebElement litext;
	@FindBy(xpath="//span[@class=\"navbar-toggler-icon\"]")
	WebElement Menubutton;
public PatymLoginlocator() {
	PageFactory.initElements(PatymBasepage.driver, this);
	
}
Logger log = LogManager.getLogger(PatymLoginlocator.class);



}
