package com.sdet.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.sdet.base.BaseTest;
import com.sdet.pages.LoginPage;
import com.sdet.pages.ProductsPage;

public class LoginTests extends BaseTest {
	
	 @Test
	    public void verifyValidLogin() {

	        LoginPage login = new LoginPage();

	        login.login("standard_user", "secret_sauce");

	        ProductsPage products = new ProductsPage();

	        Assert.assertEquals(
	            products.getPageTitle(),
	            "Products");
	    }

	    @Test
	    public void verifyInvalidLogin() {

	        LoginPage login = new LoginPage();

	        login.login("standard_user", "wrong_password");

	        Assert.assertTrue(
	            login.getErrorMessage()
	                .contains("Username and password do not match"));
	    }

	    @Test
	    public void verifyLockedUser() {

	        LoginPage login = new LoginPage();

	        login.login("locked_out_user", "secret_sauce");

	        Assert.assertTrue(
	            login.getErrorMessage().contains("locked out"));
	    }

	    @Test
	    public void verifyEmptyLogin() {

	        LoginPage login = new LoginPage();

	        login.clickLogin();

	        Assert.assertTrue(
	            login.getErrorMessage()
	                .contains("Username is required"));
	    }

}
