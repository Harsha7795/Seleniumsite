package com.Patym.loginpage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.report.ExtentReportUtils;

public class Enterintoapp extends PatymBasepage{
	@Test
	public void Clickonlink() throws InterruptedException {
		PatymLoginlocator newlog =new PatymLoginlocator();
		
		String windowId1= driver.getWindowHandle();
		System.out.println("window id:"+windowId1);
		ExtentReportUtils.addStep("Register link got clicked");
		newlog.litext.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Set<String> allwindowsno= driver.getWindowHandles();
		for(String s:allwindowsno){
			if(!s.equals(windowId1)) {
				driver.switchTo().window(s);
			}
			
		}
		Thread.sleep(10000);
		WebElement newli = driver.findElement(By.xpath("//button[@aria-label='Toggle dark theme']"));
		Actions actions = new Actions(driver);
        actions.click(newli).build().perform();
		ExtentReportUtils.addStep("Register got clicked");
		driver.switchTo().window(windowId1);
		Thread.sleep(10000);
		
		
		
	
		
	}
	

}
