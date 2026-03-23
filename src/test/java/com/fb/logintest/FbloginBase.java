package com.fb.logintest;




import java.io.File;
import java.io.IOException;
import java.time.Duration;

import javax.imageio.ImageIO;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.report.ExtentReportUtils;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;


public  class FbloginBase {
	public static WebDriver driver;
	public static void AshotScreen(WebDriver driver,String filename) {
		Screenshot screencapture = new  AShot().shootingStrategy(ShootingStrategies.viewportPasting(1000)).takeScreenshot(driver);
		File image = new File("C:\\Users\\hp\\eclipse-workspace\\Amazonap\\Screenshots\\"+filename+".png");
		try {
			ImageIO.write(screencapture.getImage(),"png", image);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	@BeforeSuite
	public void initDriver() {
		ExtentReportUtils.setUpReport();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\hp\\Downloads\\chrome driver\\chrome-win64\\chromedriver-win64\\chromedriver.exe");
		
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/device-based/regular/login/?login_attempt=1&next=https%3A%2F%2Fwww.facebook.com%2Flogin%2F%3Fnext%3Dhttps%253A%252F%252Fwww.facebook.com%252F&lwv=120&lwc=1348131");
		
		
	}
	@AfterSuite
	public void closeDriver() throws InterruptedException {
		ExtentReportUtils.addStep("Brwoser is Closed");
		Thread.sleep(5000);
		driver.quit();
		}
	
	
}
