package com.Patym.loginpage;



import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.report.ExtentReportUtils;



public class PatymBasepage {
	public static WebDriver driver;


		
	
	@BeforeSuite
	public void initDriver() {
		ExtentReportUtils.setUpReport();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\hp\\Downloads\\chrome driver\\chrome-win64\\chromedriver-win64\\chromedriver.exe");
		
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/");
		
		
	}
	@AfterSuite
	public void closeDrivers() throws InterruptedException {
		ExtentReportUtils.addStep("Brwoser is Closed");
		Thread.sleep(5000);
		driver.quit();
		}

}
