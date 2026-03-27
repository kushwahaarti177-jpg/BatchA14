package com.crm.listeners;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.crm.BaseClass.DwsLogin;

public class TakeScreenShotWithListener extends DwsLogin implements ITestListener {
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onTestStart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("onTestFailure");
    TakesScreenshot ts = (TakesScreenshot) driver;
     String date = LocalDateTime.now().toString().replace(":", "-");
     File from = ts.getScreenshotAs(OutputType.FILE);
      File to = new File("C:\\workspace\\com.crm.Advance\\src\\test\\resources\\ScreenShot1\\TestCase"+date+".png");
      try {
    	  Thread.sleep(1000);
		FileHandler.copy(from, to);
	} catch (Exception e) {
		e.printStackTrace();
	}

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkippe");

	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart");

	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onTestSkippe");
	}
	

}
