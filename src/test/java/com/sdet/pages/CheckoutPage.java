package com.sdet.pages;

import org.openqa.selenium.By;

import com.sdet.utils.WaitUtils;

public class CheckoutPage {
	private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");

    private By continueButton = By.id("continue");

    private WaitUtils wait = new WaitUtils();

    public void enterFirstName(String value) {
        wait.visible(firstName).sendKeys(value);
    }

    public void enterLastName(String value) {
        wait.visible(lastName).sendKeys(value);
    }

    public void enterPostalCode(String value) {
        wait.visible(postalCode).sendKeys(value);
    }

    public OverviewPage continueCheckout() {

        wait.clickable(continueButton).click();

        return new OverviewPage();
    }

    public void enterCustomerDetails(
        String first, String last, String zip) {

        enterFirstName(first);
        enterLastName(last);
        enterPostalCode(zip);
    }

}
