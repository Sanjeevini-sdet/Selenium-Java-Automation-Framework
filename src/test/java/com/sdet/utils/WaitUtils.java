package com.sdet.utils;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.sdet.driver.DriverFactory;
import com.sdet.config.ConfigReader;

public class WaitUtils {
	 private WebDriverWait wait;

	    public WaitUtils() {

	        wait = new WebDriverWait(
	            DriverFactory.getDriver(),
	            Duration.ofSeconds(
	                ConfigReader.getInt("explicitWait")));
	    }

	    public WebElement visible(By locator) {

	        return wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                locator));
	    }

	    public WebElement clickable(By locator) {

	        return wait.until(
	            ExpectedConditions.elementToBeClickable(
	                locator));
	    }

	    public boolean urlContains(String value) {

	        return wait.until(
	            ExpectedConditions.urlContains(value));
	    }

}
