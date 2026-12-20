package com.sdet.pages;

import org.openqa.selenium.By;

import com.sdet.utils.WaitUtils;

public class ConfirmationPage {
	private By confirmationMessage =
	        By.className("complete-header");

	    private WaitUtils wait = new WaitUtils();

	    public String getConfirmationMessage() {

	        return wait.visible(confirmationMessage)
	            .getText();
	    }

}
