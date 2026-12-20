package com.sdet.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.base.BaseTest;
import com.sdet.pages.LoginPage;
import com.sdet.pages.ProductsPage;

public class CartTests extends BaseTest {
	 @Test
	    public void verifyAddAndRemoveProduct() {

	        LoginPage login = new LoginPage();

	        login.login("standard_user", "secret_sauce");

	        ProductsPage products = new ProductsPage();

	        products.addProduct("Sauce Labs Backpack");

	        var cart = products.openCart();

	        Assert.assertTrue(
	            cart.containsProduct("Sauce Labs Backpack"));

	        // Return to products and remove item
	        com.sdet.driver.DriverFactory.getDriver()
	            .navigate().back();

	        products.removeProduct("Sauce Labs Backpack");

	        Assert.assertFalse(
	            products.openCart()
	                .containsProduct("Sauce Labs Backpack"));
	    }

}
