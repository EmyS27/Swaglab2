package StepDefs;

import Pages.Browser;
import Pages.CartPage;
import Pages.LoginPage;
import Pages.ProductsPage;
import org.openqa.selenium.WebDriver;


public class SDefcart {
    public static void main(String[] args) throws InterruptedException {
//        WebDriver Driver = Browser.driver;

        Browser.openBrowser("https://www.saucedemo.com/v1/");

        LoginPage loginPage = new LoginPage();
//        loginPage.userF();
//        loginPage.passwordF();
//        loginPage.loginF();

        Thread.sleep(5000);

        ProductsPage product1 = new ProductsPage();
        product1.addToCart();
        product1.clickOnCart();

        CartPage cart1 = new CartPage();

    }
}
