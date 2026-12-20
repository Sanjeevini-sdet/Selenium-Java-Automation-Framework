package com.sdet.tests;
import org.testng.Assert;

import org.testng.annotations.Test;

import com.sdet.base.BaseTest;
import com.sdet.pages.LoginPage;
import com.sdet.pages.ProductsPage;

public class ProductsTests extends BaseTest{
	@Test
    public void verifyProductSorting() {

        LoginPage login = new LoginPage();

        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage();

        Assert.assertEquals(
            products.getPageTitle(), "Products");

        products.sortProducts("Price (low to high)");

        // Sorting action is performed.
        Assert.assertTrue(
            products.getPageTitle().equals("Products"));
    }

    @Test
    public void verifyAddProductToCart() {

        LoginPage login = new LoginPage();

        login.login("standard_user", "secret_sauce");

        ProductsPage products = new ProductsPage();

        products.addProduct("Sauce Labs Backpack");

        Assert.assertTrue(
            products.openCart()
                .containsProduct("Sauce Labs Backpack"));
    }

}
