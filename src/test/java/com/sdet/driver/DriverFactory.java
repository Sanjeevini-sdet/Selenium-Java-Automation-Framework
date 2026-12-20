package com.sdet.driver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.sdet.config.ConfigReader;

import java.time.Duration;

public class DriverFactory {
	 private static ThreadLocal<WebDriver> driver =
		        new ThreadLocal<>();

		    public static void initDriver() {

		        String browser = ConfigReader.get("browser");

		        WebDriver webDriver;

		        switch (browser.toLowerCase()) {

		        case "chrome":

		            ChromeOptions options = new ChromeOptions();

		            if (ConfigReader.getBoolean("headless")) {
		                options.addArguments("--headless=new");
		            }

		            webDriver = new ChromeDriver(options);
		            break;

		        case "firefox":
		            webDriver = new FirefoxDriver();
		            break;

		        case "edge":
		            webDriver = new EdgeDriver();
		            break;

		        default:
		            throw new RuntimeException(
		                "Invalid browser configuration");
		        }

		        driver.set(webDriver);

		        getDriver().manage().window().maximize();

		        getDriver().manage().timeouts()
		            .pageLoadTimeout(Duration.ofSeconds(
		                ConfigReader.getInt("pageLoadTimeout")));

		        getDriver().manage().timeouts()
		            .implicitlyWait(Duration.ZERO);
		    }

		    public static WebDriver getDriver() {

		        if (driver.get() == null) {
		            throw new IllegalStateException(
		                "WebDriver is not initialized");
		        }

		        return driver.get();
		    }

		    public static void quitDriver() {

		        if (driver.get() != null) {
		            driver.get().quit();
		            driver.remove();
		        }
		    }

}
