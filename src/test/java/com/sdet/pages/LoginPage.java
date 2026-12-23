package com.sdet.pages;
import org.openqa.selenium.By;

import com.sdet.utils.WaitUtils;

public class LoginPage {
	private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage =
        By.cssSelector("[data-test='error']");

    private WaitUtils wait = new WaitUtils();

    public void enterUsername(String user) {
        wait.visible(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        wait.visible(password).sendKeys(pass);
    }

    public void clickLogin() {
        wait.clickable(loginButton).click();
    }

    /**
     * Logs into the application using the provided username and password.
     *
     * @param user application username
     * @param pass application password
     */
    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    public String getErrorMessage() {
        return wait.visible(errorMessage).getText();
    }
}
