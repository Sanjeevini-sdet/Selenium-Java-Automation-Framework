package com.sdet.listeners;


import org.testng.ITestListener;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

import com.sdet.reports.ExtentManager;
import com.sdet.utils.ScreenshotUtils;

public class TestListener implements ITestListener, ISuiteListener {

    @Override
    public void onStart(ISuite suite) {

        ExtentManager.init();
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentManager.createTest(
            result.getMethod().getMethodName());

        ExtentManager.getTest()
            .info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentManager.getTest()
            .log(Status.PASS, "Test passed");

        ExtentManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentManager.getTest()
            .fail(result.getThrowable());

        try {

            String path = ScreenshotUtils.capture(
                result.getMethod().getMethodName());

            ExtentManager.getTest()
                .addScreenCaptureFromPath(path);

        } catch (Exception e) {

            ExtentManager.getTest()
                .warning("Screenshot capture failed");
        }

        ExtentManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentManager.getTest()
            .skip(result.getThrowable());

        ExtentManager.removeTest();
    }

    @Override
    public void onFinish(ISuite suite) {

        ExtentManager.flush();
    }
	

}
