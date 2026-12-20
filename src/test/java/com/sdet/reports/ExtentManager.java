package com.sdet.reports;

import java.nio.file.Files;
import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	 private static ExtentReports extent;

	    private static ThreadLocal<ExtentTest> test =
	        new ThreadLocal<>();

	    public static synchronized void init() {

	        if (extent == null) {

	            try {
	                Files.createDirectories(
	                    Paths.get("test-output"));
	            } catch (Exception e) {
	                throw new RuntimeException(e);
	            }

	            ExtentSparkReporter reporter =
	                new ExtentSparkReporter(
	                    "test-output/ExtentReport.html");

	            extent = new ExtentReports();

	            extent.attachReporter(reporter);

	            extent.setSystemInfo(
	                "Framework", "Selenium Java");

	            extent.setSystemInfo(
	                "Testing Tool", "TestNG");
	        }
	    }

	    public static void createTest(String name) {

	        test.set(extent.createTest(name));
	    }

	    public static ExtentTest getTest() {

	        return test.get();
	    }

	    public static void removeTest() {

	        test.remove();
	    }

	    public static synchronized void flush() {

	        if (extent != null) {
	            extent.flush();
	        }
	    }

}
