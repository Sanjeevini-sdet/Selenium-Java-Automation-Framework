package com.sdet.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import com.sdet.utils.WaitUtils;

public class ProductsPage {
	private By pageTitle = By.className("title");

    private By cartIcon =
        By.className("shopping_cart_link");

    private By sortDropdown =
        By.className("product_sort_container");

    private WaitUtils wait = new WaitUtils();

    public String getPageTitle() {
        return wait.visible(pageTitle).getText();
    }

    public void addProduct(String productName) {

        String xpath =
            "//*[contains(@class,'inventory_item')]" +
            "[.//*[normalize-space()='" + productName + "']]" +
            "//button[contains(@class,'btn_inventory')]";

        wait.clickable(By.xpath(xpath)).click();
    }

    public void removeProduct(String productName) {

        String xpath =
            "//*[contains(@class,'inventory_item')]" +
            "[.//*[normalize-space()='" + productName + "']]" +
            "//button[contains(@class,'btn_inventory')]";

        wait.clickable(By.xpath(xpath)).click();
    }

    public void sortProducts(String option) {

        Select select = new Select(
            wait.visible(sortDropdown));

        select.selectByVisibleText(option);
    }

    public CartPage openCart() {

        wait.clickable(cartIcon).click();

        return new CartPage();
    }

}
