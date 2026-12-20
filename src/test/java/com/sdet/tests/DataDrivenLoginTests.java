package com.sdet.tests;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.sdet.base.BaseTest;
import com.sdet.driver.DriverFactory;
import com.sdet.pages.LoginPage;
import com.sdet.utils.JsonDataReader;

public class DataDrivenLoginTests extends BaseTest {
    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return JsonDataReader.readLoginData();
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(
        String username,
        String password,
        String expected) {

        LoginPage login = new LoginPage();

        login.login(username, password);

        if (expected.equals("success")) {

            Assert.assertTrue(
                DriverFactory.getDriver()
                    .getCurrentUrl().contains("inventory"));

        } else if (expected.equals("locked")) {

            Assert.assertTrue(
                login.getErrorMessage().contains("locked out"));
        }
    }


}
