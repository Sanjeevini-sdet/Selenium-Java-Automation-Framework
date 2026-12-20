package com.sdet.pages;

import org.openqa.selenium.By;

import com.sdet.utils.WaitUtils;

public class CartPage {
	 private By cartItems = By.className("cart_list");

	    private By checkoutButton = By.id("checkout");

	    private WaitUtils wait = new WaitUtils();

	    public boolean containsProduct(String productName) {

	        return wait.visible(cartItems)
	            .getText().contains(productName);
	    }

	    public CheckoutPage checkout() {

	        wait.clickable(checkoutButton).click();

	        return new CheckoutPage();
	    }

}
