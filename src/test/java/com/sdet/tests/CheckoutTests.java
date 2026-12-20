package com.sdet.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sdet.base.BaseTest;
import com.sdet.pages.LoginPage;
import com.sdet.pages.ProductsPage;

public class CheckoutTests extends BaseTest {

    @Test
    public void verifyEndToEndCheckout() {

        LoginPage login = new LoginPage();

        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage();

        products.addProduct("Sauce Labs Backpack");

        var cart = products.openCart();

        Assert.assertTrue(
            cart.containsProduct("Sauce Labs Backpack"));

        var checkout = cart.checkout();

        checkout.enterCustomerDetails(
            "Test",
            "User",
            "600001");

        var overview = checkout.continueCheckout();

        var confirmation = overview.finish();

        Assert.assertEquals(
            confirmation.getConfirmationMessage(),
            "Thank you for your order!");
    }
}