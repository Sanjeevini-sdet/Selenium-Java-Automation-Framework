package com.sdet.base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.sdet.driver.DriverFactory;
import com.sdet.config.ConfigReader;


public class BaseTest {
	@BeforeMethod(alwaysRun = true)
    public void setUp() {

        DriverFactory.initDriver();

        DriverFactory.getDriver()
            .get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        DriverFactory.quitDriver();
    }

}
