package com.sdet.pages;

import org.openqa.selenium.By;

import com.sdet.utils.WaitUtils;

public class OverviewPage {
	 private By finishButton = By.id("finish");

	    private WaitUtils wait = new WaitUtils();

	    public ConfirmationPage finish() {

	        wait.clickable(finishButton).click();

	        return new ConfirmationPage();
	    }

}
