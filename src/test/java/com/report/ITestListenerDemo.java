package com.report;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public  class ITestListenerDemo implements ITestListener {

	@Override
	public void onTestStart (ITestResult result) {
		ExtentReportUtils.createTest(result.getMethod().getMethodName());

	}



	@Override
	public void onFinish (ITestContext context) {
		ExtentReportUtils.flushReport();
	}



	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}



	
}
